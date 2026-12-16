# Everkeep

<p align="center">
  <img src="docs/brand/totem/everkeep-logo-green-256.png" width="180" alt="Everkeep">
</p>

Everkeep（永守）是一个死亡保护插件。玩家死亡时，如果背包里带着配置好的图腾，就消耗一个，保留物品栏和经验。

名字里的 keep 就是“留住”。它不会直接把 `keepInventory` 打开，而是把“活下来”做成一件需要消耗的物品。图腾可以放在主背包、副手、盔甲槽，甚至光标上；不用拿在主手。你可以把它当商店道具、副本奖励，或者只在活动期间发。

## 它怎么工作

玩家死亡时，Everkeep 会扫描背包、盔甲槽、副手和光标。找到配置好的图腾后扣掉一个，保留物品栏，然后把死亡事件里的掉落清空。

每个图腾可以单独设置掉落概率、是否清除消失诅咒、禁用世界，以及死亡和重生时执行的命令。比如金图腾全保留，红宝石图腾每件物品有 5% 概率掉落，蓝宝石图腾在下界不生效。

死亡事件里有两个很容易被忽略的地方：

- `setKeepInventory(true)` 不会阻止 `getDrops()` 继续生成掉落物。保留背包时必须把掉落清空，否则玩家会拿到两份物品。
- `setKeepLevel(true)` 不会阻止经验球掉落。想真正保留经验，还要把死亡事件的 `droppedExp` 清零。

## 快速开始

1. 停服，把 `Everkeep-0.1.6.jar` 放进 `plugins/`。
2. 启动服务器。
3. 编辑 `plugins/Everkeep/config.yml`。

最小配置：

```yaml
totems:
  "&6不死图腾·金":
    id: "totem_gold"
    material: "CE:nhtotem_tutorial:totem_gold"
    drop-probability: 0.0
```

`id` 可以不写，但建议写。以后改显示名的时候，已经发到玩家手里的旧物品还能继续识别。

不用 CraftEngine 的话，材质直接写原版：

```yaml
material: TOTEM_OF_UNDYING
```

4. 重载并发放：

```text
/everkeep reload
/everkeep give 不死图腾·金 <玩家名>
```

图腾名可以带空格。不写玩家名时，命令会发给自己。

## 从旧版升级

Everkeep 0.1.6 会自动读取 `plugins/NHTotem/config.yml`，并复制到 `plugins/Everkeep/config.yml`。旧图腾物品里的 PDC 标记也会继续识别。

`/nhtotem`、`/qcyreload`、`/gettotem` 仍然可用，旧权限节点也做了兼容。公开文档只写新命令，旧命令只是给升级中的服务器留一条退路。

## 兼容性

Paper 的 1.20.1、1.21.4、26.3、26.4 都实际跑过；Purpur 测过 1.20.1、1.21.4、26.3。Spigot 走的是同一套 Bukkit API，理论上能用，但我没在上面做同样的真机死亡测试。如果遇到问题，带上服务端版本和配置里的对应段落开 issue。

Folia 不支持。

CraftEngine 26.9.2 测试过。ItemsAdder 用反射做软兼容，如果它的 API 大改，这边可能需要跟着更新。

Java 字节码是 17，运行 Java 17+ 即可；Minecraft 26.1+ 的服务端需要 Java 25+。

## 命令

```text
/everkeep list
/everkeep give <图腾> [玩家]
/everkeep reload
```

权限默认只有 OP。玩家触发图腾不需要权限。

## 中文和英文消息

插件自带中文和英文两套消息。控制台默认用 `settings.language`，玩家端则可以根据客户端语言自动切换：

```yaml
settings:
  language: zh_CN
  per-player-language: true
```

中文玩家看到中文提示，英文玩家看到英文提示；关掉 `per-player-language` 后，所有人统一使用默认语言。语言文件会被复制到 `plugins/Everkeep/lang/`，可以直接改文字。

## CraftEngine 和 ItemsAdder

```yaml
material: "CE:nhtotem_tutorial:totem_gold"
material: "IA:namespace:item_id"
```

仓库里带了一个 CraftEngine 教程包，包含 7 种颜色的图腾材质、物品定义和 7 份功能配置。可以直接用，也可以只把贴图换成自己的。它只是起步模板，不带经济系统或完整的成长线。

教程包的命名空间仍然是 `nhtotem_tutorial`，这样从旧版升上来的服务器不用改配置。

## 文档

- [安装与使用](docs/USAGE.md)
- [配置说明](docs/CONFIGURATION.md)
- [CraftEngine 对接](docs/CRAFTENGINE.md)
- [常见问题](docs/FAQ.md)
- [开发与测试](docs/DEVELOPMENT.md)
- [中英双语介绍](docs/INTRO_BILINGUAL.md)
- [0.1.6 更新说明](docs/RELEASE_NOTES_0.1.6.md)
- [English introduction](docs/INTRO_EN.md)
- [CraftEngine 教程包](docs/craftengine-tutorial/everkeep_tutorial/README.md)

GitHub: https://github.com/nowheresd/Everkeep

## 开发

```bash
mvn package
mvn test
```

当前 0.1.6，28 项 MockBukkit 测试通过。MockBukkit 还没有 26.4 版本，所以自动化测试运行时仍为 26.3；主代码用 26.4 API 编译。

## License

插件代码和文档采用 MIT License，详见 [LICENSE](LICENSE)。

Minecraft 与不死图腾原始美术属于 Mojang Studios。`docs/brand/` 里的图腾衍生图仅作为本项目品牌素材，MIT 不改变其原始权利归属。
