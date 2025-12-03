package org.sonicar.bedwarsPlugin.items;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.event.Event;

public class BWReload extends BedwarsItem{
    public BWReload() {
        super(
                Material.RED_STAINED_GLASS_PANE,
                ChatColor.DARK_RED+"Reload",
                ChatColor.RED+"Reload Server",
                "reload"
        );
    }

    @Override
    public void onUse(Event e) {
        Bukkit.reload();
        Bukkit.broadcastMessage(ChatColor.GRAY + "[" + ChatColor.RED + "Reloaded" + ChatColor.GRAY + "]");
    }
}
