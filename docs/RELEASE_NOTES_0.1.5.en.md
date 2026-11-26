# Everkeep 0.1.5

This release changes the plugin name and fixes a few things that were easy to trip over when upgrading.

## Why Everkeep

The name is the idea: keep what you have.

It is not a permanent keepInventory switch. The totem is the price. A player dies with a totem, the totem is consumed, and their inventory and XP stay.

## Upgrading from NHTotem

- On first start, Everkeep reads `plugins/NHTotem/config.yml` and copies it to `plugins/Everkeep/config.yml`.
- Existing items with the old `nhtotem:totem_id` PDC key are still recognized.
- `/nhtotem`, `/qcyreload`, and `/gettotem` still work.
- Old `nhtotem.command.*` permissions map to the new `everkeep.command.*` nodes.

The public docs only use the new commands. The old ones are compatibility paths for servers that have not updated their menus yet.

## Changes

- **Cursor totems work.** A totem held on the cursor now counts as carried.
- **Duplicate display names warn.** If two totems have the same visible name, the console tells you that `/everkeep give` may only find one of them.
- **Old-brand migration.** NHTotem config folders and PDC keys are included in the migration path.
- **Chinese and English messages.** The console uses `settings.language`; players switch by client language. Files live in `plugins/Everkeep/lang/`.
- **New command layout.** `/everkeep` is the primary command, with `/nhtotem` and `/ek` as aliases.
- **28 MockBukkit tests pass.**

The 0.1.4 fixes for XP drops, duplicate IDs, totem names with spaces, invalid drop probabilities, and ItemsAdder soft dependency are still included.

## Compatibility

- Paper / Purpur 1.20.1 - 26.3: tested
- Spigot 1.20.1+: built on the Bukkit API, not fully regression-tested
- CraftEngine 26.9.2: optional
- ItemsAdder: optional, reflection-based
- Folia: not supported
- Java 17 bytecode; Java 17+ runtime; Java 25+ for Minecraft 26.1+ servers

## Install

1. Stop the server.
2. Remove the old NHTotem / Everkeep jar.
3. Put `Everkeep-0.1.5.jar` into `plugins/`.
4. Start the server.
5. Edit `plugins/Everkeep/config.yml`.
6. Run `/everkeep reload`.

When upgrading from NHTotem, do not delete `plugins/NHTotem` before the first start. Let Everkeep copy the config first.

## Assets

- `Everkeep-0.1.5.jar`
- `Everkeep-CraftEngine-Tutorial-v1.2.zip`

## SHA-256

```text
Everkeep-0.1.5.jar
05F1871BF0439F08229D998B1E9F391CF5C949BE81F8F7DF6B4246CEFC286C3F

Everkeep-CraftEngine-Tutorial-v1.2.zip
F59DC9BD8E57D7B5BEB913DEF931F655E57A9693A08DE7766EBB69AC81DC2F65
```
