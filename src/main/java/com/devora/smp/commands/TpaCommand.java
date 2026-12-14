package com.devora.smp.commands;

import com.devora.smp.DeVoraSMP;
import com.devora.smp.TabManager;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TpaCommand implements CommandExecutor {
    private final DeVoraSMP plugin;
    public TpaCommand(DeVoraSMP plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) return true;
        if (args.length != 1) {
            p.sendMessage(TabManager.color("&c/tpa <игрок>"));
            return true;
        }
        Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null || target == p) {
            p.sendMessage(TabManager.color("&cИгрок не найден"));
            return true;
        }
        plugin.tpa().request(p, target);
        p.sendMessage(TabManager.color("&aЗапрос отправлен &f" + target.getName()));
        target.sendMessage(TabManager.apply("&e" + p.getName() + " &aхочет телепортироваться к вам. &e/tpaccept &7или &e/tpdeny", target));
        return true;
    }
}
