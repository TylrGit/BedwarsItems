package org.sonicar.bedwarsPlugin.items;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Entity;
import org.bukkit.event.Event;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.sonicar.bedwarsPlugin.BedwarsPlugin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class BedwarsItem {
    private static final Map<String, BedwarsItem> items = new HashMap<>();
    private static final ArrayList<String> itemIds = new ArrayList<>();
    public static final NamespacedKey key = new NamespacedKey(BedwarsPlugin.getInstance(), "bedwars_item");
    private final ItemStack item;

    protected BedwarsItem(Material material, String name, String lore, String id) {
        this.item = createItem(material, name, lore, id);
        items.put(id, this);
        itemIds.add(id);
    }

    private ItemStack createItem(Material material, String name, String lore, String id) {
        ItemStack item = new ItemStack(material);
        ItemMeta itemMeta = item.getItemMeta();

        if (itemMeta != null) {
            itemMeta.setDisplayName(name);
            itemMeta.setLore(List.of(lore));
            itemMeta.getPersistentDataContainer().set(key, PersistentDataType.STRING, id);
        }

        item.setItemMeta(itemMeta);

        return item;
    }


    // Get item by id
    public static boolean hasItem(String id) {
        return items.containsKey(id);
    }

    public static BedwarsItem getBedwarsItem(String id) {
        return items.get(id);
    }

    public static ItemStack getItemStack(String id) {
        return items.get(id).item.clone();
    }

    public static List<String> getItemIds() {
        return List.copyOf(itemIds);
    }

    // If bedwars item, return bedwars related item, if not, return null
    public static BedwarsItem isBedwarsItem(ItemStack item) {
        if (item == null || item.getType() == Material.AIR) {
            return null;
        }
        ItemMeta itemMeta = item.getItemMeta();
        if (itemMeta == null) {
            return null;
        }

        // If has bedwars_item tag, return the related BedwarsItem object
        if (itemMeta.getPersistentDataContainer().has(key, PersistentDataType.STRING)) {
            String id = itemMeta.getPersistentDataContainer().get(key, PersistentDataType.STRING);
//            Bukkit.broadcastMessage("[Item Id] " + item.getItemMeta().getDisplayName());
            return getBedwarsItem(id);
        }

        return null;
    }

    public static BedwarsItem isBedwarsEntity(Entity entity) {
        // If has bedwars_item tag, return the related BedwarsItem object
        if (entity.getPersistentDataContainer().has(key, PersistentDataType.STRING)) {
            String id = entity.getPersistentDataContainer().get(key, PersistentDataType.STRING);
            return getBedwarsItem(id);
        }

        return null;
    }

    public abstract void onUse(Event e);
}
