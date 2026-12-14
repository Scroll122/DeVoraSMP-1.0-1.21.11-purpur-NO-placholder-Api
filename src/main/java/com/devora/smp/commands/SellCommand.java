package com.devora.smp.commands;

import com.devora.smp.DeVoraSMP;
import com.devora.smp.TabManager;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class SellCommand implements CommandExecutor {
    private final DeVoraSMP plugin;
    public SellCommand(DeVoraSMP plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) return true;

        double total = 0;
        ItemStack[] contents = p.getInventory().getContents();
        for (int i = 0; i < contents.length; i++) {
            ItemStack item = contents[i];
            if (item == null || item.getType() == Material.AIR) continue;
            double price = plugin.getConfig().getDouble("sell." + item.getType().name(), -1);
            if (price < 0) continue;
            double sum = price * item.getAmount();
            plugin.economy().add(p, sum);
            total += sum;
            p.getInventory().setItem(i, null);
        }

        if (total <= 0) {
            p.sendMessage(TabManager.color("&cНет предметов для продажи"));
            return true;
        }
        p.sendMessage(TabManager.apply("&aПродано на &e" + total + " %currency%", p));
        return true;
    }
}
