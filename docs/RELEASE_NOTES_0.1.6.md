# Everkeep 0.1.6

这个版本只做一件事：把服务端支持推进到 **Paper / Purpur 26.4**。

功能、配置格式和命令都没有变化。

## 更新内容

- 主代码改为针对 **Paper API 26.4 build 71-alpha** 编译。
- 在 **Paper 26.4 build 71** 上实际启动过，`/everkeep list`、`/everkeep help` 正常。
- 仍然保留对 Paper / Purpur 1.20.1、1.21.4、26.3 的兼容。
- 插件仍然是 Java 17 字节码；26.4 服务端需要 Java 25+。
- 0.1.5 的多语言、NHTotem 迁移、光标图腾、重复显示名警告等全部保留。

## 关于测试

MockBukkit 目前还没有 `mockbukkit-v26.4` 发布，所以：

- 主代码用 Paper 26.4 API 编译；
- 28 项自动化测试仍运行在 MockBukkit v26.3 / Paper 26.3 API 上；
- 测试通过后，再在真实 Paper 26.4 服务端上做启动和命令验证。

等 MockBukkit 发布 v26.4 后，再把测试运行时切回 26.4。

## 升级

直接把 `Everkeep-0.1.6.jar` 替换进 `plugins/`，重启即可。不需要改配置。

从 NHTotem 升级的服务器仍然会保留原来的配置迁移逻辑。

## 兼容性

- Paper 1.20.1、1.21.4、26.3、26.4：实测
- Purpur 1.20.1、1.21.4、26.3：实测；26.4 尚未单独测试
- Spigot 1.20.1+：Bukkit API 理论兼容，未完整真机回归
- CraftEngine 26.9.2：可选
- ItemsAdder：可选，反射兼容
- Folia：不支持

26.4 目前还是 alpha 构建，如果 Paper 后续改动 API，这里可能需要再跟一次。

## 文件

- `Everkeep-0.1.6.jar`
- `Everkeep-0.1.6-src.zip`

SHA-256：

```text
Everkeep-0.1.6.jar
5F7B9A88BC33D7F006E2A23B887B820CEC14E4081577B55FB11EE140960C7BFE
```

---

仓库：https://github.com/Nowheresd/Everkeep
