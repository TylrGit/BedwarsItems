package org.sonicar.bedwarsPlugin.items;

import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.entity.Egg;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.Silverfish;
import org.bukkit.event.Event;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;
import org.sonicar.bedwarsPlugin.BedwarsPlugin;

public class BWBridgeEgg extends BedwarsItem {
    public BWBridgeEgg() {
        super(
                Material.EGG,
                ChatColor.WHITE+"Bridge Egg",
                ChatColor.GRAY+"Creates a bridge of wool below while travelling",
                "bridge_egg"
        );
    }

    @Override
    public void onUse(Event event) {
        if (event instanceof ProjectileLaunchEvent e){
            Egg projectile = (Egg) e.getEntity();
            World world = projectile.getWorld();
            Player player = (Player) projectile.getShooter();
            BedwarsPlugin plugin = BedwarsPlugin.getInstance();

            new BukkitRunnable() {
                @Override
                public void run() {
                    if (projectile == null || projectile.isDead() || !projectile.isValid()) {
                        this.cancel();
                        return;
                    }

                    // Spawn wool underneath
                    Location location = projectile.getLocation();
                    Vector down1 = new Vector(0, -1, 0);

                    Vector direction = projectile.getVelocity().clone().normalize();
                    Location below = location.clone().add(down1);
                    // Left and right offsets for wider bridge
                    Location left = location.clone().add(new Vector(-direction.getZ(), 0, direction.getX()).multiply(0.5).add(down1));
                    Location right = location.clone().add(new Vector(direction.getZ(), 0, -direction.getX()).multiply(0.5).add(down1));

                    Location[] locations = new Location[]{below, left, right};
                    for (Location loc : locations) {
                        Block block = loc.getBlock();
                        if (block.getType() == Material.AIR) {
                            // Player.getColor() function
                            Bukkit.getScheduler().runTaskLater(plugin, () -> {
                                block.setType(Material.RED_WOOL);
                            }, 3L);
                        }

                        // Also do right each location behind just incase gaps happen
                        Block blockBehind = loc.clone().add(direction.multiply(-0.5)).getBlock();
                        if (blockBehind.getType() == Material.AIR) {
                            // Player.getColor() function
                            Bukkit.getScheduler().runTaskLater(plugin, () -> {
                                blockBehind.setType(Material.RED_WOOL);
                            }, 3L);
                        }
                    }

                    player.playSound(player, Sound.ENTITY_TURTLE_EGG_CRACK, 0.75f, 1);
                }
            }.runTaskTimer(plugin, 2L, 1L);
        }
    }
}
