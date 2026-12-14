package com.devora.smp;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class AhGui {
    public static final String TITLE = "§6Аукцион";

    public static void open(DeVoraSMP plugin, Player p) {
        Inventory inv = Bukkit.createInventory(null, 54, TITLE);
        int slot = 0;
        for (AhManager.Lot lot : plugin.ah().lots()) {
            if (slot >= 54) break;
            ItemStack item = lot.item.clone();
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                List<String> lore = new ArrayList<>();
                lore.add("§7Продавец: §f" + lot.sellerName);
                lore.add("§7Цена: §a" + lot.price + " " + plugin.getConfig().getString("currency", "$"));
                lore.add("§eЛКМ — купить");
                meta.setLore(lore);
                item.setItemMeta(meta);
            }
            inv.setItem(slot++, item);
        }
        p.openInventory(inv);
    }
}
