package com.devora.smp.listeners;

import com.devora.smp.DeVoraSMP;
import com.devora.smp.ShopGui;
import com.devora.smp.TabManager;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class ShopListener implements Listener {
    private final DeVoraSMP plugin;

    public ShopListener(DeVoraSMP plugin) { this.plugin = plugin; }

    @EventHandler
    public void onClick(InventoryClickEvent e) {
        if (!e.getView().getTitle().equals(ShopGui.TITLE)) return;
        e.setCancelled(true);
        if (!(e.getWhoClicked() instanceof Player p)) return;
        ItemStack clicked = e.getCurrentItem();
        if (clicked == null || clicked.getType() == Material.AIR) return;

        String key = clicked.getType().name();
        double price = plugin.getConfig().getDouble("shop." + key, -1);
        if (price < 0) return;

        if (!plugin.economy().withdraw(p, price)) {
            p.sendMessage(TabManager.apply("&cНедостаточно средств! Нужно &e" + price + " %currency%", p));
            return;
        }
        p.getInventory().addItem(new ItemStack(clicked.getType(), 1));
        p.sendMessage(TabManager.apply("&aКуплено: &f" + clicked.getType().name() + " &aза &e" + price + " %currency%", p));
        p.playSound(p.getLocation(), org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
    }
}
