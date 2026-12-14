package com.devora.smp;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

import java.util.List;

public class ScoreboardManager {
    private final DeVoraSMP plugin;

    public ScoreboardManager(DeVoraSMP plugin) { this.plugin = plugin; }

    public void start() {
        Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            var bsm = Bukkit.getScoreboardManager();
            if (bsm == null) return;
            for (Player p : Bukkit.getOnlinePlayers()) {
                Scoreboard sb = bsm.getNewScoreboard();
                Objective obj = sb.registerNewObjective("devora", "dummy",
                        TabManager.apply(plugin.getConfig().getString("scoreboard.title", "&6DeVoraSMP"), p));
                obj.setDisplaySlot(DisplaySlot.SIDEBAR);
                List<String> lines = plugin.getConfig().getStringList("scoreboard.lines");
                int score = lines.size();
                for (String line : lines) {
                    obj.getScore(TabManager.apply(line, p)).setScore(score--);
                }
                p.setScoreboard(sb);
            }
        }, 0, 40);
    }
}
