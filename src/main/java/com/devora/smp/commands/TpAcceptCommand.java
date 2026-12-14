package com.devora.smp.commands;

import com.devora.smp.DeVoraSMP;
import com.devora.smp.TabManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TpAcceptCommand implements CommandExecutor {
    private final DeVoraSMP plugin;
    public TpAcceptCommand(DeVoraSMP plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) return true;
        Player from = plugin.tpa().getRequester(p);
        if (from == null) {
            p.sendMessage(TabManager.color("&cНет активных запросов"));
            return true;
        }
        plugin.tpa().clear(p);
        from.teleport(p.getLocation());
        from.sendMessage(TabManager.color("&aТелепорт принят"));
        p.sendMessage(TabManager.color("&aВы приняли телепорт от &f" + from.getName()));
        return true;
    }
}
