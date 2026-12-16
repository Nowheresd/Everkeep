# Everkeep 0.1.6

This release only moves server support forward to **Paper / Purpur 26.4**.

There are no gameplay, config, or command changes.

## Changes

- Main code now compiles against **Paper API 26.4 build 71-alpha**.
- Started on a real **Paper 26.4 build 71** server; `/everkeep list` and `/everkeep help` work.
- Compatibility with Paper / Purpur 1.20.1, 1.21.4, and 26.3 is still retained.
- The plugin is still Java 17 bytecode. Minecraft 26.4 servers require Java 25+.
- The 0.1.5 multilingual messages, NHTotem migration, cursor totems, and duplicate-name warning are unchanged.

## About the tests

MockBukkit has not published `mockbukkit-v26.4` yet, so:

- The main code is compiled against the Paper 26.4 API.
- The 28 automated tests still run on MockBukkit v26.3 / Paper 26.3 API.
- After the tests pass, the build is started on a real Paper 26.4 server to verify startup and commands.

When MockBukkit publishes v26.4, the test runtime can move back to 26.4.

## Upgrading

Replace the jar in `plugins/` with `Everkeep-0.1.6.jar` and restart. No config changes are needed.

Servers upgrading from NHTotem keep the existing config migration path.

## Compatibility

- Paper 1.20.1, 1.21.4, 26.3, 26.4: tested
- Purpur 1.20.1, 1.21.4, 26.3: tested; 26.4 has not been tested separately
- Spigot 1.20.1+: built on the Bukkit API, not fully regression-tested
- CraftEngine 26.9.2: optional
- ItemsAdder: optional, reflection-based
- Folia: not supported

Minecraft 26.4 is still an alpha build. If Paper changes the API again, another small follow-up may be needed.

## Files

- `Everkeep-0.1.6.jar`
- `Everkeep-0.1.6-src.zip`

SHA-256:

```text
Everkeep-0.1.6.jar
5F7B9A88BC33D7F006E2A23B887B820CEC14E4081577B55FB11EE140960C7BFE
```

---

Repository: https://github.com/Nowheresd/Everkeep
