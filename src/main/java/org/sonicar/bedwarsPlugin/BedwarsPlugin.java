package org.sonicar.bedwarsPlugin;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.sonicar.bedwarsPlugin.commands.BWGive;
import org.sonicar.bedwarsPlugin.handlers.*;
import org.sonicar.bedwarsPlugin.items.*;

public final class BedwarsPlugin extends JavaPlugin {
    // Allows other classes to reference plugin
    private static BedwarsPlugin instance;

    public static void playerError(Player player, String msg) {
        player.sendMessage(ChatColor.RED + "Bedwars Error: " + msg);
    }

    // On start
    @Override
    public void onEnable() {
        instance = this;
        getLogger().info("Plugin Loaded");

        // Registers Commands
        getCommand("bwgive").setExecutor(new BWGive());

        // Registers Listeners
        new UseItemHandler(this);
        new FireballKB(this);
        new PlaceBlockHandler(this);
        new EmptyBucketHandler(this);
        new ThrowHandler(this);

        // Register Items
        new BWFireball();
        new BWWater();
        new BWReload();
        new BWBedBug();
        new BWTNT();
        new BWBridgeEgg();
        new BWPopupTower();
    }

    // On stop
    @Override
    public void onDisable() {
        getLogger().info("Shutting Down");
    }

    public static BedwarsPlugin getInstance() {
        return instance;
    }
}

