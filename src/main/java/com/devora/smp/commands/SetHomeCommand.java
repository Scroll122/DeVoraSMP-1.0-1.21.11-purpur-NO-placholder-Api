package com.devora.smp.commands;

import com.devora.smp.DeVoraSMP;
import com.devora.smp.TabManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SetHomeCommand implements CommandExecutor {
    private final DeVoraSMP plugin;
    public SetHomeCommand(DeVoraSMP plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) return true;
        String name = args.length > 0 ? args[0] : "home";
        plugin.homes().set(p, name, p.getLocation());
        p.sendMessage(TabManager.color("&aДом &f" + name + " &aустановлен"));
        return true;
    }
}
