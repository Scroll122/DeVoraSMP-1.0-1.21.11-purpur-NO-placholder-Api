package com.devora.smp;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class TabManager {
    private final DeVoraSMP plugin;

    public TabManager(DeVoraSMP plugin) { this.plugin = plugin; }

    public void start() {
        Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            for (Player p : Bukkit.getOnlinePlayers()) {
                String header = apply(plugin.getConfig().getString("tab.header", ""), p);
                String footer = apply(plugin.getConfig().getString("tab.footer", ""), p);
                p.setPlayerListHeaderFooter(header, footer);
            }
        }, 0, 40);
    }

    public static String color(String s) {
        return ChatColor.translateAlternateColorCodes('&', s == null ? "" : s);
    }

    /** Заменяет %player%, %online%, %balance%, %currency% и красит. p может быть null. */
    public static String apply(String s, Player p) {
        if (s == null) return "";
        String out = s
                .replace("%online%", String.valueOf(Bukkit.getOnlinePlayers().size()))
                .replace("%currency%", DeVoraSMP.instance.getConfig().getString("currency", "$"));
        if (p != null) {
            out = out
                    .replace("%player%", p.getName())
                    .replace("%balance%", String.valueOf(DeVoraSMP.instance.economy().get(p)));
        }
        return color(out);
    }
}
