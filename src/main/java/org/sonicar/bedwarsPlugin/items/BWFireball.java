package org.sonicar.bedwarsPlugin.items;

import org.bukkit.*;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Fireball;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.util.Vector;
import org.sonicar.bedwarsPlugin.BedwarsPlugin;

public class BWFireball extends BedwarsItem {
    public BWFireball() {
        super(
            Material.FIRE_CHARGE,
            ChatColor.RED+"Fireball",
            ChatColor.GRAY+"Right-click to throw",
            "fireball"
        );
    }

    @Override
    public void onUse(Event event) {
        PlayerInteractEvent e = (PlayerInteractEvent) event;
        Player player = e.getPlayer();

        Location location = player.getLocation();
        Fireball fireball = player.getWorld().spawn(location.add(new Vector(0, 1.5, 0)), Fireball.class);
        fireball.setYield(2.0f);

        Vector vector = location.getDirection();
        fireball.setVelocity(vector.normalize().multiply(1.5));

        fireball.setShooter(player);

        player.playSound(player, Sound.ENTITY_GHAST_SHOOT, 1, 0.9f);

        // Remove after 400 ticks == 20 seconds
        Bukkit.getScheduler().runTaskLater(BedwarsPlugin.getInstance(), () -> {
            if (!fireball.isDead() && fireball.isValid()) {
                fireball.remove();
            }
        }, 400L);
    }
}
