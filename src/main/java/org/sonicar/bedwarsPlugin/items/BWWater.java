package org.sonicar.bedwarsPlugin.items;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.event.Event;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;


public class BWWater extends BedwarsItem {
    public BWWater() {
        super(
                Material.WATER_BUCKET,
                ChatColor.AQUA+"Water Bucket",
                ChatColor.GRAY+"Single-use bucket",
                "water_bucket"
        );
    }

    @Override
    public void onUse(Event event) {
        return;
    }
}
