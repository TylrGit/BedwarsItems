package org.sonicar.bedwarsPlugin.items;

import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Chest;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Directional;
import org.bukkit.entity.Player;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Vector;
import org.sonicar.bedwarsPlugin.BedwarsPlugin;

public class BWPopupTower extends BedwarsItem{
    public BWPopupTower() {
        super(
                Material.CHEST,
                ChatColor.YELLOW+"Pop-up Tower",
                ChatColor.GRAY+"A pop-up defense",
                "popup_tower"
        );
    }

    // Crappy way of doing, fix later?
    private static final Vector[] woolVectors = new Vector[] {
            // Door layer 1
            new Vector(1, 0, -1),
            new Vector(2, 0, 0),
            new Vector(2, 0, 1),
            new Vector(1, 0, 2),
            new Vector(0, 0, 2),
            new Vector(-1, 0, 2),
            new Vector(-2, 0, 1),
            new Vector(-2, 0, 0),
            new Vector(-1,0,-1),
            // Door layer 2
            new Vector(1, 1, -1),
            new Vector(2, 1, 0),
            new Vector(2, 1, 1),
            new Vector(1, 1, 2),
            new Vector(0, 1, 2),
            new Vector(-1, 1, 2),
            new Vector(-2, 1, 1),
            new Vector(-2, 1, 0),
            new Vector(-1,1,-1),
            // No door layer 1
            new Vector(1, 2, -1),
            new Vector(2, 2, 0),
            new Vector(2, 2, 1),
            new Vector(1, 2, 2),
            new Vector(0, 2, 2),
            new Vector(-1, 2, 2),
            new Vector(-2, 2, 1),
            new Vector(-2, 2, 0),
            new Vector(-1,2,-1),
            new Vector(0,2,-1),
            // No door layer 2
            new Vector(-1,3,-1),
            new Vector(0,3,-1),
            new Vector(1, 3, -1),
            new Vector(2, 3, 0),
            new Vector(2, 3, 1),
            new Vector(1, 3, 2),
            new Vector(0, 3, 2),
            new Vector(-1, 3, 2),
            new Vector(-2, 3, 1),
            new Vector(-2, 3, 0),
            // No door layer 3 (same layer as tower floor)
            new Vector(-1,4,-1),
            new Vector(0,4,-1),
            new Vector(1, 4, -1),
            new Vector(2, 4, 0),
            new Vector(1, 4, 2),
            new Vector(0, 4, 2),
            new Vector(2, 4, 1),
            new Vector(-1, 4, 2),
            new Vector(-2, 4, 1),
            new Vector(-2, 4, 0),
            // Floor fill
            new Vector(-2, 4, -1),
            new Vector(2, 4, -1),
            new Vector(2, 4, 2),
            new Vector(-2, 4, 2),
            new Vector(-1, 4, 1),
            new Vector(-1, 4, 0),
            new Vector(0, 4, 0),
            new Vector(1, 4, 0),
            new Vector(1, 4, 1),

            // Spikes layer 1
            new Vector(-2, 4, -2),
            new Vector(0, 4, -2),
            new Vector(2, 4, -2),
            new Vector(3, 4, -1),
            new Vector(3, 4, 2),
            new Vector(2, 4, 3),
            new Vector(0, 4, 3),
            new Vector(-2, 4, 3),
            new Vector(-3, 4, 2),
            new Vector(-3, 4, -1),
            // Spikers layer 2
            new Vector(-2, 5, -2),
            new Vector(-1, 5, -2),
            new Vector(0, 5, -2),
            new Vector(1, 5, -2),
            new Vector(2, 5, -2),
            new Vector(3, 5, -1),
            new Vector(3, 5, 0),
            new Vector(3, 5, 1),
            new Vector(3, 5, 2),
            new Vector(2, 5, 3),
            new Vector(1, 5, 3),
            new Vector(0, 5, 3),
            new Vector(-1, 5, 3),
            new Vector(-2, 5, 3),
            new Vector(-3, 5, 2),
            new Vector(-3, 5, 1),
            new Vector(-3, 5, 0),
            new Vector(-3, 5, -1),
            // Spikers layer 3 (same as spikes layer 1)
            new Vector(-2, 6, -2),
            new Vector(0, 6, -2),
            new Vector(2, 6, -2),
            new Vector(3, 6, -1),
            new Vector(3, 6, 2),
            new Vector(2, 6, 3),
            new Vector(0, 6, 3),
            new Vector(-2, 6, 3),
            new Vector(-3, 6, 2),
            new Vector(-3, 6, -1),
    };



    @Override
    public void onUse(Event event) {
        if (event instanceof BlockPlaceEvent e) {
            Block block = e.getBlockPlaced();
            BlockData blockData = block.getBlockData();
            Location chestLocation = block.getLocation();
            if (blockData instanceof Directional directional) {
                BlockFace direction = directional.getFacing();
                double radians = switch (direction) {
                    case SOUTH -> Math.toRadians(180);
                    case WEST  -> Math.toRadians(90);
                    case EAST  -> Math.toRadians(270);
                    default    -> 0;
                };

                Player player = e.getPlayer();
                int delay = 0;
                for (Vector vector : woolVectors) {
                    Vector rotated = vector.clone().rotateAroundY(radians);
                    rotated.setX(Math.round(rotated.getX()));
                    rotated.setZ(Math.round(rotated.getZ()));
                    Location placeLocation = chestLocation.clone().add(rotated);


                    Bukkit.getScheduler().runTaskLater(BedwarsPlugin.getInstance(), () -> {
                        if(placeLocation.getBlock().getType() == Material.AIR) {
                            placeLocation.getBlock().setType(Material.RED_WOOL);
                        }
                        player.playSound(player, Sound.ENTITY_TURTLE_EGG_CRACK, 0.75f, 1);
                    }, delay);

                    delay += 1; // In ticks
                }

                Vector ladderBase = new Vector(0, 0, 1);

                Vector rotatedLadder = ladderBase.clone().rotateAroundY(radians);
                rotatedLadder.setX(Math.round(rotatedLadder.getX()));
                rotatedLadder.setZ(Math.round(rotatedLadder.getZ()));
                Location ladderLocation = chestLocation.clone().add(rotatedLadder);

                for (int i = 0; i < 5; i++) {
                    Location test = ladderLocation.clone().add(new Vector(0, i, 0));

                    Bukkit.getScheduler().runTaskLater(BedwarsPlugin.getInstance(), () -> {
                        // Makes sure ladder is not replacing a block & behind ladder is the wool
                        // && placeLocation.clone().add(rotated).getBlock().getType() == Material.RED_WOOL
                        if(test.getBlock().getType() == Material.AIR) {
                            test.getBlock().setType(Material.LADDER);

                            BlockData data = test.getBlock().getBlockData();
                            if (data instanceof Directional ladderDirectional) {
                                ladderDirectional.setFacing(direction);
                                test.getBlock().setBlockData(ladderDirectional);
                            }

                        }
                        player.playSound(player, Sound.ENTITY_TURTLE_EGG_CRACK, 0.75f, 1);
                    }, delay);

                    delay += 1;
                }
            }
        }
    }
}
