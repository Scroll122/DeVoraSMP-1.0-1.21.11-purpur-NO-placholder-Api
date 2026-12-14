package com.devora.smp.commands;

import com.devora.smp.AhGui;
import com.devora.smp.DeVoraSMP;
import com.devora.smp.TabManager;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class AhCommand implements CommandExecutor {
    private final DeVoraSMP plugin;
    public AhCommand(DeVoraSMP plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) return true;

        if (args.length >= 2 && args[0].equalsIgnoreCase("sell")) {
            ItemStack inHand = p.getInventory().getItemInMainHand();
            if (inHand.getType() == Material.AIR) {
                p.sendMessage(TabManager.color("&cВозьмите предмет в руку"));
                return true;
            }
            double price;
            try { price = Double.parseDouble(args[1]); }
            catch (Exception ex) {
                p.sendMessage(TabManager.color("&cНеверная цена"));
                return true;
            }
            if (price <= 0) {
                p.sendMessage(TabManager.color("&cЦена должна быть больше 0"));
                return true;
            }
            plugin.ah().add(p, inHand, price);
            p.getInventory().setItemInMainHand(null);
            p.sendMessage(TabManager.apply("&aЛот выставлен за &e" + price + " %currency%", p));
            return true;
        }

        AhGui.open(plugin, p);
        return true;
    }
}
