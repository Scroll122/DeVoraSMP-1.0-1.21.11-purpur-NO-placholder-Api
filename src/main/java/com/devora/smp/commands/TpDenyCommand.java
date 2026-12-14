package com.devora.smp.commands;

import com.devora.smp.DeVoraSMP;
import com.devora.smp.TabManager;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TpDenyCommand implements CommandExecutor {
    private final DeVoraSMP plugin;
    public TpDenyCommand(DeVoraSMP plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!(sender instanceof Player p)) return true;
        Player from = plugin.tpa().getRequester(p);
        plugin.tpa().clear(p);
        if (from != null) {
            from.sendMessage(TabManager.color("&cЗапрос отклонён"));
        }
        p.sendMessage(TabManager.color("&cВы отклонили запрос"));
        return true;
    }
}
