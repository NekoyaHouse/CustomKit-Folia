package dev.mahiro.customkit;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {
    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        CustomKit.chosen.remove(event.getEntity());
    }

    @EventHandler
    public void safeCheck(PlayerQuitEvent event) {
        CustomKit.chosen.remove(event.getPlayer());
    }
}
