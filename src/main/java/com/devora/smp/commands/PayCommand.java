package com.devora.smp.commands;

import com.devora.smp.DeVoraSMP;
import com.devora.smp.TabManager;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class PayCommand implements CommandExecutor {
    private final DeVoraSMP plugin;
    public PayCommand(DeVoraSMP plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) {
            sender.sendMessage("Только для игроков");
            return true;
        }
        if (args.length != 2) {
            p.sendMessage(TabManager.color("&c/pay <игрок> <сумма>"));
            return true;
        }
        Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null || target == p) {
            p.sendMessage(TabManager.color("&cИгрок не найден"));
            return true;
        }
        double amount;
        try { amount = Double.parseDouble(args[1]); }
        catch (Exception ex) {
            p.sendMessage(TabManager.color("&cНеверная сумма"));
            return true;
        }
        if (amount <= 0) {
            p.sendMessage(TabManager.color("&cСумма должна быть больше 0"));
            return true;
        }
        if (!plugin.economy().withdraw(p, amount)) {
            p.sendMessage(TabManager.apply("&cНедостаточно средств! Баланс: &e%balance% %currency%", p));
            return true;
        }
        plugin.economy().add(target, amount);
        p.sendMessage(TabManager.apply("&aПереведено &e" + amount + " %currency% &aигроку &f" + target.getName(), p));
        target.sendMessage(TabManager.apply("&aПолучено &e" + amount + " %currency% &aот &f" + p.getName(), target));
        return true;
    }
}
