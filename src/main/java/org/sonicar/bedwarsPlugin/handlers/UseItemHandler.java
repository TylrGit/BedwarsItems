package org.sonicar.bedwarsPlugin.handlers;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.sonicar.bedwarsPlugin.BedwarsPlugin;
import org.sonicar.bedwarsPlugin.items.BedwarsItem;

public class UseItemHandler implements Listener {
    public UseItemHandler(BedwarsPlugin plugin) {
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onItemUse(PlayerInteractEvent e) {
        // Only right click
        if (e.getAction() == Action.LEFT_CLICK_AIR || e.getAction() == Action.LEFT_CLICK_BLOCK) return;

        // Check if belongs to plugin
        ItemStack item = e.getItem();
        BedwarsItem bedwarsItem = BedwarsItem.isBedwarsItem(item);
        if (bedwarsItem == null) return;

        Material type = item.getType();
        /** [DEV] Red_stained_glass = reload button bypass */
        if ((type.isBlock()
                && !type.equals(Material.RED_STAINED_GLASS_PANE))
                || type.equals(Material.WATER_BUCKET)
                || type.equals(Material.LAVA_BUCKET)
                || type.equals(Material.SNOWBALL)
                || type.equals(Material.EGG)) {
            return;
        }

        Player player = e.getPlayer();

        // Custom function run
        e.setCancelled(true);
        bedwarsItem.onUse(e);

        // Get rid of item by 1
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
