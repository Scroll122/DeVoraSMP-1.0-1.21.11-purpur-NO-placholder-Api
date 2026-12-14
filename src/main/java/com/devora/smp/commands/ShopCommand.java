package com.devora.smp.commands;

import com.devora.smp.DeVoraSMP;
import com.devora.smp.ShopGui;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ShopCommand implements CommandExecutor {
    private final DeVoraSMP plugin;
    public ShopCommand(DeVoraSMP plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) return true;
        ShopGui.open(plugin, p);
        return true;
    }
}
