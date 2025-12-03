package org.sonicar.bedwarsPlugin.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.sonicar.bedwarsPlugin.BedwarsPlugin;
import org.sonicar.bedwarsPlugin.items.BedwarsItem;

import java.util.List;
import java.util.stream.Collectors;

public class BWGive implements CommandExecutor, TabCompleter {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String label, String[] args) {
        if (commandSender instanceof Player) {
            Player player = (Player) commandSender;

            if (args.length == 0) {
                BedwarsPlugin.playerError(player, "Missing item id /bwgive [id]");
                return true;
            }

            String id = args[0].toLowerCase();

            if (!BedwarsItem.hasItem(id)) {
                BedwarsPlugin.playerError(player, id + " was not found");
                return true;
            }

            player.getInventory().addItem(BedwarsItem.getItemStack(id));
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender commandSender, Command command, String name, String[] args) {
        if (commandSender instanceof Player) {
            if (args.length == 1) {
                return BedwarsItem.getItemIds().stream()
                        .filter(s -> s.startsWith(args[0].toLowerCase()))
                        .collect(Collectors.toList());
            }
        }
        return List.of();
    }

}
