# Everkeep（永守）介绍

[中文](#中文) · [English](#english)

---

## 中文

Everkeep（永守）是一个死亡保护插件。玩家死亡时，如果背包里带着配置好的图腾，就消耗一个，保留物品栏和经验。

它适合不想直接开 `keepInventory` 的服务器。死亡还是要有代价，但没必要把整包东西都爆掉。图腾可以放在主背包、副手、盔甲槽，甚至光标上；不用拿在主手。你可以把它当商店道具、副本奖励，或者只在活动期间发。

### 它怎么工作

玩家死亡时，Everkeep 会扫描背包、盔甲槽、副手和光标。找到配置好的图腾后扣掉一个，保留物品栏，然后清空死亡事件里的掉落。

每个图腾可以单独设置掉落概率、是否清除消失诅咒、禁用世界，以及死亡和重生时执行的命令。比如金图腾全保留，红宝石图腾每件物品有 5% 概率掉落，蓝宝石图腾在下界不生效。

死亡事件里有两个很容易被忽略的地方：

- `setKeepInventory(true)` 不会阻止 `getDrops()` 继续生成掉落物。保留背包时必须把掉落清空，否则玩家会拿到两份物品。
- `setKeepLevel(true)` 不会阻止经验球掉落。想真正保留经验，还要把死亡事件的 `droppedExp` 清零。

### 配置

```yaml
settings:
  language: zh_CN
  per-player-language: true
  keep-level: true
  totem-effect: true
  drop-mode: drop

totems:
  "&6不死图腾·金":
    id: "totem_gold"
    material: "CE:nhtotem_tutorial:totem_gold"
    drop-probability: 0.0
```

`id` 可以不写，但建议写。以后改显示名时，已经发到玩家手里的旧物品还能继续识别。

不想用 CraftEngine 的话，材质直接写原版：

```yaml
material: TOTEM_OF_UNDYING
```

### 中文和英文消息

插件自带中文和英文两套消息。控制台默认用 `settings.language`，玩家开启 `per-player-language` 后会按客户端语言自动切换。

语言文件在：

```text
plugins/Everkeep/lang/zh_CN.yml
plugins/Everkeep/lang/en_US.yml
```

可以直接改文案，改完执行 `/everkeep reload`。

### 命令

```text
/everkeep list
/everkeep give <图腾> [玩家]
/everkeep reload
```

权限默认只有 OP。玩家触发图腾不需要权限。

### 兼容性

- Paper 1.20.1、1.21.4、26.3、26.4：实测
- Purpur 1.20.1、1.21.4、26.3：实测
- Spigot 1.20.1+：Bukkit API 理论兼容，未完整真机回归
- CraftEngine 26.9.2：可选
- ItemsAdder：可选，反射兼容
- Folia：不支持
- Java 17 字节码，Java 17+ 运行；26.1+ 服务端需要 Java 25+

### 从 NHTotem 升级

Everkeep 0.1.6 会自动读取 `plugins/NHTotem/config.yml`，复制到 `plugins/Everkeep/config.yml`。旧图腾物品里的 PDC 标记继续识别，`/nhtotem`、`/qcyreload`、`/gettotem` 也仍然可用。

首次启动时不要先删 `plugins/NHTotem`，让插件完成配置复制。

### 安装

1. 停服，把 `Everkeep-0.1.6.jar` 放进 `plugins/`。
2. 启动服务器。
3. 编辑 `plugins/Everkeep/config.yml`。
4. 执行 `/everkeep reload`。
5. 用 `/everkeep give` 发一个图腾测试。

### 链接

- GitHub：https://github.com/nowheresd/Everkeep
- 文档：https://github.com/nowheresd/Everkeep/tree/main/docs
- Issues：https://github.com/nowheresd/Everkeep/issues

### License

Everkeep 采用 MIT License。Minecraft 与不死图腾原始美术属于 Mojang Studios；图腾衍生图仅作为本项目品牌素材，MIT 不改变其原始权利归属。

---

## English

Everkeep is a death-protection plugin. When a player dies with a configured totem in their inventory, the totem is consumed and the player keeps their inventory and XP.

It is for servers that do not want a permanent keepInventory switch. Death should still cost something, but losing an entire inventory is too harsh. The totem can be in the main inventory, an armor slot, the offhand, or even on the cursor. It does not need to be held. You can use it as a shop item, a dungeon reward, or something you only hand out during events.

### What it does

When a player dies, Everkeep scans the main inventory, armor slots, offhand, and cursor. If it finds a configured totem, it removes one and keeps the player's items. The death drops are then cleared.

Each totem can have its own drop chance, Vanishing Curse handling, disabled worlds, and death or respawn commands. One totem can keep everything, another can drop each item with a 5% chance, and a third can be disabled in the Nether.

There are two death-event details that are easy to miss:

- `setKeepInventory(true)` does not stop `getDrops()` from producing drops. The drops must be cleared, or the player keeps the items and receives a second copy on the ground.
- `setKeepLevel(true)` does not stop experience from dropping. The death event's `droppedExp` must also be cleared.

### Configuration

```yaml
settings:
  language: en_US
  per-player-language: true
  keep-level: true
  totem-effect: true
  drop-mode: drop

totems:
  "&6Totem of Gold":
    id: "totem_gold"
    material: "CE:nhtotem_tutorial:totem_gold"
    drop-probability: 0.0
```

The `id` is optional, but it is worth setting. It lets you rename the totem later without breaking items already in player inventories.

Without CraftEngine, use a vanilla material:

```yaml
material: TOTEM_OF_UNDYING
```

### Chinese and English messages

The plugin ships with Chinese and English messages. The console uses `settings.language`; with `per-player-language` enabled, players get messages in their client language.

The files are copied to:

```text
plugins/Everkeep/lang/zh_CN.yml
plugins/Everkeep/lang/en_US.yml
```

Edit the text and run `/everkeep reload`.

### Commands

```text
/everkeep list
/everkeep give <totem> [player]
/everkeep reload
```

Permissions default to OP only. Players do not need a permission to trigger a totem.

### Compatibility

- Paper 1.20.1, 1.21.4, 26.3, 26.4: tested
- Purpur 1.20.1, 1.21.4, 26.3: tested
- Spigot 1.20.1+: built on the Bukkit API, not fully regression-tested
- CraftEngine 26.9.2: optional
- ItemsAdder: optional, reflection-based
- Folia: not supported
- Java 17 bytecode; Java 17+ runtime; Java 25+ for Minecraft 26.1+ servers

### Upgrading from NHTotem

Everkeep 0.1.6 reads `plugins/NHTotem/config.yml` and copies it to `plugins/Everkeep/config.yml`. Existing items with the old PDC key keep working, and `/nhtotem`, `/qcyreload`, and `/gettotem` remain available.

Do not delete `plugins/NHTotem` before the first start. Let Everkeep copy the config first.

### Installation

1. Stop the server and put `Everkeep-0.1.6.jar` into `plugins/`.
2. Start the server.
3. Edit `plugins/Everkeep/config.yml`.
4. Run `/everkeep reload`.
5. Test with `/everkeep give`.

### Links

- GitHub: https://github.com/nowheresd/Everkeep
- Documentation: https://github.com/nowheresd/Everkeep/tree/main/docs
- Issues: https://github.com/nowheresd/Everkeep/issues

### License

Everkeep is released under the MIT License. Minecraft and the original Totem of Undying artwork belong to Mojang Studios. The totem-derived brand assets remain subject to their original rights.
