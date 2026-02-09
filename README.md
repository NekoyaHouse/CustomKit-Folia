# 📦 {插件名称}

[![Paper 1.21.8](https://img.shields.io/badge/Paper-1.21.8-3498db?logo=minecraft)](https://papermc.io)
[![License](https://img.shields.io/badge/License-MIT-green)](LICENSE)
[![Downloads](https://img.shields.io/badge/Downloads-0-blue)](releases)
[![Issues](https://img.shields.io/github/issues/{用户名}/{仓库名})](https://github.com/{用户名}/{仓库名}/issues)

> 一个高性能、功能丰富的 Minecraft 装备包（Kit）管理系统，专为 Paper 1.21.8 优化

## 🌟 特性

- ✅ **直观的 GUI 界面** - 通过可视化界面浏览、领取装备包
- ⚡ **高性能设计** - 异步数据加载，零卡顿体验
- 🕒 **灵活冷却系统** - 支持全局/个人冷却时间、VIP 免冷却
- 🔒 **精细权限控制** - 每个装备包可独立设置权限节点
- 🎨 **完全自定义** - 自定义装备包图标、描述、物品排列
- 💎 **高级物品支持** - 完美支持附魔、耐久、自定义名称/lore、NBT 数据
- 📊 **数据持久化** - 使用 SQLite/MySQL 存储玩家领取记录
- 🌐 **多语言支持** - 内置中英文配置，轻松扩展其他语言
- 🛠️ **开发者友好** - 提供完整 API 供其他插件集成

## 📥 安装指南

1. 下载最新版本的 `{插件名称}.jar`：
    - [GitHub Releases](https://github.com/{用户名}/{仓库名}/releases)
    - 或从 CI 构建获取（如适用）

2. 将 JAR 文件放入服务器的 `plugins/` 目录：
   ```bash
   your-server/
   └── plugins/
       └── {插件名称}.jar