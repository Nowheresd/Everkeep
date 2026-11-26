# Everkeep 0.1.5

这个版本换了名字，也补了几处升级时容易踩到的地方。

## 为什么叫 Everkeep

中文里可以叫它“永守”。

Everkeep 想表达的东西很简单：把东西留住。

不是无条件打开 `keepInventory`，而是让“活下来”变成一件需要消耗的物品。玩家带着图腾死亡，图腾 -1，背包和经验留下。名字比 NHTotem 更接近插件本身在做的事。

## 从 NHTotem 升级

- 首次启动会读取 `plugins/NHTotem/config.yml`，复制到 `plugins/Everkeep/config.yml`。
- 旧图腾物品里的 `nhtotem:totem_id` PDC 键仍然能识别。
- `/nhtotem`、`/qcyreload`、`/gettotem` 仍然可用。
- 旧权限节点 `nhtotem.command.*` 会映射到新的 `everkeep.command.*`。

公开文档只写新命令。旧命令是给正在升级的服务器留的退路，不是新功能。

## 修复和改动

- **支持光标上的图腾**：玩家把图腾拿在光标上死亡，也会正常消耗。
- **重复显示名提醒**：两个图腾显示名相同时会警告，避免 `/everkeep give` 永远只匹配到其中一个。
- **旧品牌数据迁移**：新增 NHTotem 配置目录和 PDC 键的兼容。
- **中文 / 英文消息**：控制台使用 `settings.language`，玩家按客户端语言自动切换，语言文件在 `plugins/Everkeep/lang/`。
- **重新整理命令权限**：主命令改为 `/everkeep`，别名保留 `/nhtotem`、`/ek`。
- **补充测试**：28 项 MockBukkit 测试通过。

0.1.4 里修复的经验掉落、重复 id、带空格图腾名、NaN 掉落概率、ItemsAdder 软依赖等问题，在 0.1.5 中仍然保留。

## 兼容性

- Paper / Purpur 1.20.1 - 26.3：实测
- Spigot 1.20.1+：Bukkit API 理论兼容，未完整真机回归
- CraftEngine 26.9.2：可选
- ItemsAdder：可选，反射兼容
- Folia：不支持
- Java 17 字节码，Java 17+ 运行；26.1+ 服务端需要 Java 25+

## 安装

1. 停服。
2. 删除旧 NHTotem / Everkeep jar。
3. 把 `Everkeep-0.1.5.jar` 放进 `plugins/`。
4. 启动服务器。
5. 编辑 `plugins/Everkeep/config.yml`。
6. 执行 `/everkeep reload`。

从 NHTotem 升级时不要手动删 `plugins/NHTotem`，让插件先完成配置复制。

## 资源

- `Everkeep-0.1.5.jar`
- `Everkeep-CraftEngine-Tutorial-v1.2.zip`

### SHA-256

```text
Everkeep-0.1.5.jar
05F1871BF0439F08229D998B1E9F391CF5C949BE81F8F7DF6B4246CEFC286C3F

Everkeep-CraftEngine-Tutorial-v1.2.zip
F59DC9BD8E57D7B5BEB913DEF931F655E57A9693A08DE7766EBB69AC81DC2F65
```
