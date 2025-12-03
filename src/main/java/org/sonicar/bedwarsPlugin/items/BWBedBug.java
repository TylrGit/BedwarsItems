package org.sonicar.bedwarsPlugin.items;

import org.bukkit.*;
import org.bukkit.entity.*;
import org.bukkit.event.Event;
import org.bukkit.event.entity.ProjectileHitEvent;

public class BWBedBug extends BedwarsItem {
    public BWBedBug() {
        super(
                Material.SNOWBALL,
                ChatColor.WHITE+"Bedbug",
                ChatColor.GRAY+"Spawns a silverfish upon landing",
                "bed_bug"
        );
    }

    @Override
    public void onUse(Event event) {
        if (event instanceof ProjectileHitEvent e){
            Projectile projectile = e.getEntity();
            Location location = projectile.getLocation();
            Silverfish silverfish = projectile.getWorld().spawn(location, Silverfish.class);
            silverfish.setCustomName(ChatColor.GRAY + "Bed Bug");

            // Possibly add dies in 15 seconds like fireball, but imo makes item useless
        }
    }
}
