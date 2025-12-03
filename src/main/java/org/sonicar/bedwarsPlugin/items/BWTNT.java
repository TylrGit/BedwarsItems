package org.sonicar.bedwarsPlugin.items;

import org.bukkit.*;
import org.bukkit.block.Block;

import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.Event;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.scheduler.BukkitRunnable;
import org.sonicar.bedwarsPlugin.BedwarsPlugin;

public class BWTNT extends BedwarsItem {
    public BWTNT() {
        super(
                Material.TNT,
                ChatColor.RED+"TNT",
                ChatColor.GRAY+"Ignites when placed",
                "tnt"
        );
    }

    @Override
    public void onUse(Event event) {
        if (event instanceof BlockPlaceEvent e) {
            Block block = e.getBlockPlaced();
            Location location = block.getLocation();

            TNTPrimed tnt = block.getWorld().spawn(location, TNTPrimed.class);
            tnt.setCustomNameVisible(true);

            new BukkitRunnable() {
                @Override
                public void run() {
                    if (tnt.isDead() || !tnt.isValid() || tnt.getFuseTicks() <= 0) {
                        this.cancel();
                        return;
                    }

                    double timeLeft = tnt.getFuseTicks() / 20.0;
                    double rounded = Math.round(timeLeft * 10.0) / 10.0;

                    tnt.setCustomName(ChatColor.RED + String.valueOf(rounded));
                }
            }.runTaskTimer(BedwarsPlugin.getInstance(), 0L, 1L);
        }
    }
}
