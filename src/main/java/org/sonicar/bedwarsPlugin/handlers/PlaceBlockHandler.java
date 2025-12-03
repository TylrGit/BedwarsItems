package org.sonicar.bedwarsPlugin.handlers;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.block.BlockState;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.sonicar.bedwarsPlugin.BedwarsPlugin;
import org.sonicar.bedwarsPlugin.items.BedwarsItem;

public class PlaceBlockHandler implements Listener {
    public PlaceBlockHandler(BedwarsPlugin plugin) {
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent e) {
        ItemStack item = e.getItemInHand();
        BedwarsItem bedwarsItem = BedwarsItem.isBedwarsItem(item);
        if (bedwarsItem == null) return;

        // Custom function run
        e.setCancelled(true);
        bedwarsItem.onUse(e);


        // Get rid of item by 1
        Player player = e.getPlayer();
        int amountInHand = item.getAmount();
        if (amountInHand > 1) {
            item.setAmount(amountInHand - 1);
        } else {
            if (e.getHand() == EquipmentSlot.HAND) {
                player.getInventory().setItemInMainHand(null);
            } else {
                player.getInventory().setItemInOffHand(null);
            }
        }
    }
}
