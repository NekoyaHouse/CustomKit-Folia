package dev.mahiro.customkit;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CommandHandler implements CommandExecutor {
    private final Map<Player, Long> lastTime = new ConcurrentHashMap<>();

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        block31:
        {
            block30:
            {
                if (args.length < 1) break block30;
                switch (args[0]) {
                    case "create": {
                        if (sender instanceof Player player) {
                            if (args.length >= 3 && args[2].equalsIgnoreCase("public")) {
                                try {
                                    FileUtil.createPublicKitFile(player, args[1]);
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                                return true;
                            }
                            if (args.length >= 2) {
                                try {
                                    FileUtil.createPlayerKitFile(player, args[1]);
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                                break;
                            }
                            player.sendMessage(ChatColor.RED + "正确使用:/kit create <Kit名称>");
                            break;
                        }
                        CustomKit.INSTANCE.getLogger().info(ChatColor.YELLOW + "Console couldn't not use this command!");
                        break;
                    }
                    case "delete": {
                        if (sender instanceof Player) {
                            Player player = (Player) sender;
                            if (args.length >= 3 && args[2].equalsIgnoreCase("public")) {
                                FileUtil.deletePublicKitFile(player, args[1]);
                                return true;
                            }
                            if (args.length >= 2) {
                                FileUtil.deletePlayerKitFile(player, args[1]);
                                break;
                            }
                            player.sendMessage(ChatColor.RED + "正确使用:/kit delete <Kit名称>");
                            break;
                        }
                        CustomKit.INSTANCE.getLogger().info(ChatColor.YELLOW + "Console couldn't not use this command!");
                        break;
                    }
                    case "rename": {
                        if (sender instanceof Player player) {
                            if (args.length >= 4 && args[3].equalsIgnoreCase("public")) {
                                FileUtil.renamePublicKit(player, args[1], args[2]);
                                return true;
                            }
                            if (args.length >= 3) {
                                FileUtil.renamePlayerKit(player, args[1], args[2]);
                                break;
                            }
                            player.sendMessage(ChatColor.RED + "正确使用:/kit rename <原Kit名称> <新Kit名称>");
                            break;
                        }
                        break block31;
                    }
                    case "help": {
                        this.sendHelpMessage(sender);
                        break;
                    }
                    default: {
                        if (sender instanceof Player player) {
                            if (this.lastTime.containsKey(player)) {
                                if (System.currentTimeMillis() - this.lastTime.get(player) < 5000L) {
                                    player.sendMessage(MessageUtil.prefix() + ChatColor.RED + "冷却中...");
                                    break;
                                } else {
                                    FileUtil.loadKit(player, args[0]);
                                    this.lastTime.replace(player, System.currentTimeMillis());
                                }
                                break;
                            } else {
                                FileUtil.loadKit(player, args[0]);
                                this.lastTime.put(player, System.currentTimeMillis());
                            }
                            break;
                        }
                        CustomKit.INSTANCE.getLogger().info(ChatColor.YELLOW + "Console couldn't not use this command!");
                    }
                }
                break block31;
            }
            this.sendHelpMessage(sender);
        }
        return true;
    }

    private void sendHelpMessage(CommandSender sender) {
        sender.sendMessage(MessageUtil.color("&e&lCustom&6&lKits&9&l&o----->&a&l使用帮助"));
        sender.sendMessage(MessageUtil.color("&d&l/rkit &b&o前往kit制作室"));
        sender.sendMessage(MessageUtil.color("&d&l/kit create <Kit名称> &b&o创建kit"));
        sender.sendMessage(MessageUtil.color("&d&l/kit delete <Kit名称> &b&o删除kit"));
        sender.sendMessage(MessageUtil.color("&d&l/kit rename <原Kit名称> <新Kit名称> &b&o重命名kit"));
        sender.sendMessage(MessageUtil.color("&d&l/kit <Kit名称> 选择kit"));
        sender.sendMessage(MessageUtil.color("&d&l/kit help &b&o显示帮助"));
        sender.sendMessage(MessageUtil.color("&atips: &e'<>' &a为必填参数 &e'[]' &a为选填参数"));
        sender.sendMessage(MessageUtil.color("&9&l----------------------->"));
    }
}