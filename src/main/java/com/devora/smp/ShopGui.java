package com.devora.smp;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class ShopGui {
    public static final String TITLE = "§6Магазин";

    public static void open(DeVoraSMP plugin, Player p) {
        Inventory inv = Bukkit.createInventory(null, 27, TITLE);
        var section = plugin.getConfig().getConfigurationSection("shop");
        if (section == null) {
            p.openInventory(inv);
            return;
        }
        int slot = 0;
        for (String key : section.getKeys(false)) {
            if (slot >= 27) break;
            Material m = Material.matchMaterial(key);
            if (m == null) continue;
            double price = section.getDouble(key);
            ItemStack item = new ItemStack(m);
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                meta.setDisplayName("§e" + m.name());
                List<String> lore = new ArrayList<>();
                lore.add("§7Цена: §a" + price + " " + plugin.getConfig().getString("currency", "$"));
                lore.add("§7ЛКМ — купить 1 шт.");
                meta.setLore(lore);
                item.setItemMeta(meta);
            }
            inv.setItem(slot++, item);
        }
        p.openInventory(inv);
    }
}
