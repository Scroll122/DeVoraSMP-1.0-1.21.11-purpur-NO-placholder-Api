package com.devora.smp.commands;

import com.devora.smp.DeVoraSMP;
import com.devora.smp.TabManager;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class HomeCommand implements CommandExecutor {
    private final DeVoraSMP plugin;
    public HomeCommand(DeVoraSMP plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) return true;
        String name = args.length > 0 ? args[0] : "home";
        Location loc = plugin.homes().get(p, name);
        if (loc == null) {
            p.sendMessage(TabManager.color("&cДом &f" + name + " &cне найден"));
            return true;
        }
        p.teleport(loc);
        p.sendMessage(TabManager.color("&aТелепорт домой &f" + name));
        return true;
    }
}
