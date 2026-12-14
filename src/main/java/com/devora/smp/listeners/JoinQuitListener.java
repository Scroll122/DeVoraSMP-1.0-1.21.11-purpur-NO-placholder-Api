package com.devora.smp.listeners;

import com.devora.smp.DeVoraSMP;
import com.devora.smp.TabManager;
import net.kyori.adventure.text.Component;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class JoinQuitListener implements Listener {
    private final DeVoraSMP plugin;

    public JoinQuitListener(DeVoraSMP plugin) { this.plugin = plugin; }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player p = e.getPlayer();

        e.joinMessage(Component.text(TabManager.apply(
                plugin.getConfig().getString("messages.join", "&8[&a+&8] &f%player%"), p)));

        String welcome = plugin.getConfig().getString("messages.welcome",
                "&6&lДобро пожаловать, &e%player%&6&l!\n&7Онлайн: &f%online%\n&7Баланс: &a%balance% %currency%");
        for (String line : welcome.split("\n")) {
            p.sendMessage(TabManager.apply(line, p));
        }

        p.sendTitle(
                TabManager.apply(plugin.getConfig().getString("messages.title", "&6&lDeVoraSMP"), p),
                TabManager.apply(plugin.getConfig().getString("messages.subtitle", "&7Приятной игры!"), p),
                10, 60, 10);
        p.playSound(p.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1f);

        if (!p.hasPlayedBefore()) {
            double bonus = plugin.getConfig().getDouble("first-join-bonus", 500.0);
            plugin.economy().add(p, bonus);
            p.sendMessage(TabManager.apply("&aБонус за первый вход: &e" + bonus + " %currency%", p));
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent e) {
        e.quitMessage(Component.text(TabManager.apply(
                plugin.getConfig().getString("messages.quit", "&8[&c-&8] &f%player%"), e.getPlayer())));
    }
}
