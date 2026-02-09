package dev.mahiro.customkit;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Objects;

public final class CustomKit extends JavaPlugin {
    public static CustomKit INSTANCE;

    public static ArrayList<Player> chosen = new ArrayList<>();

    @Override
    public void onEnable() {
        INSTANCE = this;
        saveDefaultConfig();

        Bukkit.getPluginManager().registerEvents(new PlayerListener(), this);

        Objects.requireNonNull(Bukkit.getPluginCommand("kit")).setExecutor(new CommandHandler());
    }
}
