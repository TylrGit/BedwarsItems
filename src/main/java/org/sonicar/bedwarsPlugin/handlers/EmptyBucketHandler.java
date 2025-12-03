package org.sonicar.bedwarsPlugin.handlers;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.persistence.PersistentDataType;
import org.sonicar.bedwarsPlugin.BedwarsPlugin;
import org.sonicar.bedwarsPlugin.items.BedwarsItem;

public class EmptyBucketHandler implements Listener {
    public EmptyBucketHandler(BedwarsPlugin plugin) {
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onEmptyBucket(PlayerBucketEmptyEvent e) {
        Player player = e.getPlayer();

        ItemStack item;

        EquipmentSlot hand = e.getHand();
        PlayerInventory inventory = player.getInventory();
        if (hand == EquipmentSlot.HAND) {
            item = inventory.getItemInMainHand().clone();
        } else {
            item = inventory.getItemInOffHand().clone();
        }

        BedwarsItem bedwarsItem = BedwarsItem.isBedwarsItem(item);
        if (bedwarsItem == null) return;

        bedwarsItem.onUse(e);

        // Bucket removal has to be delayed because bucket is null while MC switches bucket from filled to unfilled
        Bukkit.getScheduler().runTaskLater(BedwarsPlugin.getInstance(), () -> {
            if (hand == EquipmentSlot.HAND) {
                inventory.setItemInMainHand(null);
            } else {
                inventory.setItemInOffHand(null);            }
        }, 1L);
    }
}
