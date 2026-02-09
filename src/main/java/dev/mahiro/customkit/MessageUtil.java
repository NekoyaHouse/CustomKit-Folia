package dev.mahiro.customkit;

import net.md_5.bungee.api.ChatColor;

public class MessageUtil {
    public static String color(String s) {
        return ChatColor.translateAlternateColorCodes('&', s);
    }

    public static String prefix() {
        return MessageUtil.color(CustomKit.INSTANCE.getConfig().getString("prefix"));
    }
}
