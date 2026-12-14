package com.devora.smp.commands;

import com.devora.smp.DeVoraSMP;
import com.devora.smp.TabManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class BalCommand implements CommandExecutor {
    private final DeVoraSMP plugin;
    public BalCommand(DeVoraSMP plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("Только для игроков");
            return true;
        }
        p.sendMessage(TabManager.apply("&7Баланс: &a%balance% %currency%", p));
        return true;
    }
}
