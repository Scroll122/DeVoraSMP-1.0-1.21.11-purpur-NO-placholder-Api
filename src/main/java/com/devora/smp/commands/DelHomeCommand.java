package com.devora.smp.commands;

import com.devora.smp.DeVoraSMP;
import com.devora.smp.TabManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class DelHomeCommand implements CommandExecutor {
    private final DeVoraSMP plugin;
    public DelHomeCommand(DeVoraSMP plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) return true;
        String name = args.length > 0 ? args[0] : "home";
        boolean ok = plugin.homes().del(p, name);
        p.sendMessage(TabManager.color(ok ? "&aДом &f" + name + " &aудалён" : "&cДом &f" + name + " &cне найден"));
        return true;
    }
}
