package org.sonicar.bedwarsPlugin.handlers;

import org.bukkit.Bukkit;
import org.bukkit.entity.Egg;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.player.PlayerEggThrowEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.persistence.PersistentDataType;
import org.sonicar.bedwarsPlugin.BedwarsPlugin;
import org.sonicar.bedwarsPlugin.items.BedwarsItem;

public class ThrowHandler implements Listener {
    public ThrowHandler(BedwarsPlugin plugin) {
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler
    public void onThrow(ProjectileLaunchEvent e) {
        if (e.getEntity().getShooter() instanceof Player player) {
            PlayerInventory inventory = player.getInventory();

            ItemStack item = inventory.getItemInMainHand();
            BedwarsItem bedwarsItem = BedwarsItem.isBedwarsItem(item);

            if (bedwarsItem == null) {
                item = inventory.getItemInOffHand();
                bedwarsItem = BedwarsItem.isBedwarsItem(item);
            }
            if (bedwarsItem == null) {
                return;
            }

            // Get id from item
            String id = item.getItemMeta().getPersistentDataContainer().get(BedwarsItem.key, PersistentDataType.STRING);

            // Tag entity with the same id as the item
            e.getEntity().getPersistentDataContainer().set(BedwarsItem.key, PersistentDataType.STRING, id);

            bedwarsItem.onUse(e);
        }
    }

    // For bed bug spawn
    @EventHandler
    public void onLand(ProjectileHitEvent e) {
        Projectile projectile = e.getEntity();

        BedwarsItem bedwarsItem = BedwarsItem.isBedwarsEntity(projectile);
        if (bedwarsItem != null) {
            bedwarsItem.onUse(e);
        }
    }

    // Cancel bridge egg chickens
    @EventHandler
    public void onEggThrow(PlayerEggThrowEvent e) {
        Egg egg = e.getEgg();
        if (egg.getShooter() instanceof Player) {
            if(BedwarsItem.isBedwarsEntity(e.getEgg()) == null) return;
            e.setHatching(false);
        }
    }
}
