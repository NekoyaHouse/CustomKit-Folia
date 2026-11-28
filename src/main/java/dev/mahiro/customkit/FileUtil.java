package dev.mahiro.customkit;

import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

public class FileUtil {
    public static void createPlayerKitFile(Player player, String kitName) throws IOException {
        File Kit = new File(CustomKit.getPlugin(CustomKit.class).getDataFolder() + "/PlayerKits/" + player.getUniqueId() + "/" + kitName + ".yml");
        File KitDir = new File(CustomKit.getPlugin(CustomKit.class).getDataFolder() + "/PlayerKits/" + player.getUniqueId());
        if (!KitDir.exists() && !KitDir.mkdirs()) {
            CustomKit.INSTANCE.getLogger().warning("Couldn't create new folder!");
        }
        if (!Kit.exists()) {
            if (!Kit.createNewFile()) {
                CustomKit.INSTANCE.getLogger().warning("Couldn't create new file!");
            }
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("CreateKit")).replaceAll("%kit%", kitName)));
        } else {
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("CoverKit")).replaceAll("%kit%", kitName)));
        }
        YamlConfiguration kitConfig = YamlConfiguration.loadConfiguration(Kit);
        for (int i = 0; i < player.getInventory().getMaxStackSize(); ++i) {
            if (player.getInventory().getItem(i) == null || Objects.requireNonNull(player.getInventory().getItem(i)).getType().equals(Material.AIR))
                continue;
            kitConfig.set(String.valueOf(i), player.getInventory().getItem(i));
        }
        kitConfig.save(Kit);
    }

    public static void createPublicKitFile(Player player, String kitName) throws IOException {
        File Kit = new File(CustomKit.getPlugin(CustomKit.class).getDataFolder() + "/Kits/" + kitName + ".yml");
        File KitDir = new File(CustomKit.getPlugin(CustomKit.class).getDataFolder() + "/Kits");
        if (!KitDir.exists() && !KitDir.mkdirs()) {
            CustomKit.INSTANCE.getLogger().warning("Couldn't create new folder!");
        }
        if (!Kit.exists()) {
            if (!Kit.createNewFile()) {
                CustomKit.INSTANCE.getLogger().warning("Couldn't create new file!");
            }
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("CreateKit")).replaceAll("%kit%", kitName)));
        } else {
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("CoverKit")).replaceAll("%kit%", kitName)));
        }
        YamlConfiguration kitConfig = YamlConfiguration.loadConfiguration(Kit);
        for (int i = 0; i < player.getInventory().getMaxStackSize(); ++i) {
            if (player.getInventory().getItem(i) == null || Objects.requireNonNull(player.getInventory().getItem(i)).getType().equals(Material.AIR))
                continue;
            kitConfig.set(String.valueOf(i), player.getInventory().getItem(i));
        }
        kitConfig.save(Kit);
    }

    public static void deletePlayerKitFile(Player player, String kitName) {
        File Kit = new File(CustomKit.getPlugin(CustomKit.class).getDataFolder() + "/PlayerKits/" + player.getUniqueId() + "/" + kitName + ".yml");
        if (Kit.exists()) {
            if (!Kit.delete()) {
                CustomKit.INSTANCE.getLogger().warning("Couldn't delete kit file!");
            }
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("DeleteKit")).replaceAll("%kit%", kitName)));
        } else {
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("hasNoKit")).replaceAll("%kit%", kitName)));
        }
    }

    public static void deletePublicKitFile(Player player, String kitName) {
        File Kit = new File(CustomKit.getPlugin(CustomKit.class).getDataFolder() + "/Kits/" + kitName + ".yml");
        if (Kit.exists()) {
            if (!Kit.delete()) {
                CustomKit.INSTANCE.getLogger().warning("Couldn't delete kit file!");
            }
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("DeleteKit")).replaceAll("%kit%", kitName)));
        } else {
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("hasNoKit")).replaceAll("%kit%", kitName)));
        }
    }

    public static void renamePublicKit(Player player, String oldName, String newName) {
        File Kit = new File(CustomKit.getPlugin(CustomKit.class).getDataFolder() + "/Kits/" + oldName + ".yml");
        if (Kit.exists()) {
            if (!Kit.renameTo(new File(CustomKit.getPlugin(CustomKit.class).getDataFolder() + "/Kits/" + newName + ".yml"))) {
                CustomKit.INSTANCE.getLogger().warning("Couldn't rename kit file!");
            }
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("RenameKit")).replaceAll("%oldName%", oldName).replaceAll("%newName%", newName)));
        } else {
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("hasNoKit")).replaceAll("%kit%", oldName)));
        }
    }

    public static void renamePlayerKit(Player player, String oldName, String newName) {
        File Kit = new File(CustomKit.getPlugin(CustomKit.class).getDataFolder() + "/PlayerKits/" + oldName + ".yml");
        if (Kit.exists()) {
            if (!Kit.renameTo(new File(CustomKit.getPlugin(CustomKit.class).getDataFolder() + "/PlayerKits/" + newName + ".yml"))) {
                CustomKit.INSTANCE.getLogger().warning("Couldn't rename kit file!");
            }
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("RenameKit")).replaceAll("%oldName%", oldName).replaceAll("%newName%", newName)));
        } else {
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("hasNoKit")).replaceAll("%kit%", oldName)));
        }
    }

    public static void loadKit(Player player, String kitName) {
        File Kit = new File(CustomKit.getPlugin(CustomKit.class).getDataFolder() + "/PlayerKits/" + player.getUniqueId() + "/" + kitName + ".yml");
        File publicKit = new File(CustomKit.getPlugin(CustomKit.class).getDataFolder() + "/Kits/" + kitName + ".yml");
        if (CustomKit.chosen.contains(player)) {
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("twiceChoose"))));
            return;
        }
        if (Kit.exists()) {
            try {
                YamlConfiguration kitConfig = YamlConfiguration.loadConfiguration(Kit);
                player.getInventory().clear();
                loadKitItems(player, kitConfig);
                CustomKit.chosen.add(player);
                player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("Choose")).replaceAll("%kit%", kitName)));
            } catch (NumberFormatException ignored) {
            }
        } else if (publicKit.exists()) {
            try {
                YamlConfiguration kitConfig = YamlConfiguration.loadConfiguration(publicKit);
                player.getInventory().clear();
                loadKitItems(player, kitConfig);
                CustomKit.chosen.add(player);
                player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("Choose")).replaceAll("%kit%", kitName)));
            } catch (NumberFormatException ignored) {
            }
        } else {
            player.sendMessage(MessageUtil.prefix() + MessageUtil.color(Objects.requireNonNull(CustomKit.INSTANCE.getConfig().getString("hasNoKit")).replaceAll("%kit%", kitName)));
        }
    }

    private static void loadKitItems(Player player, YamlConfiguration kitConfig) {
        Set<Material> blacklist = EnumSet.noneOf(Material.class);
        for (String name : CustomKit.INSTANCE.getConfig().getStringList("blacklist")) {
            Material material = Material.matchMaterial(name.trim());
            if (material != null) {
                blacklist.add(material);
            } else {
                CustomKit.INSTANCE.getLogger().warning("Unknown material in blacklist: " + name);
            }
        }
        kitConfig.getKeys(false).forEach(key -> {
            int slot = Integer.parseInt(key);
            ItemStack item = kitConfig.getItemStack(key);
            if (item != null && !blacklist.contains(item.getType())) {
                player.getInventory().setItem(slot, item);
            }
        });
    }
}
