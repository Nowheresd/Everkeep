# Everkeep

<p align="center">
  <img src="brand/totem/everkeep-logo-green-256.png" width="180" alt="Everkeep">
</p>

Everkeep is a death-protection plugin. When a player dies with a configured totem in their inventory, the totem is consumed and the player keeps their inventory and XP.

The “keep” in the name is the whole idea. It is not a keepInventory switch that is always on. The totem is the price. You can give it to players, sell it, use it as a dungeon reward, or only hand it out during events.

## What it does

When a player dies, Everkeep looks through the main inventory, armor slots, offhand, and cursor. If it finds a configured totem, it removes one and keeps the player’s items. The death drops are cleared so the player does not keep the items and receive a second copy on the ground.

Each totem can have its own drop chance, Vanishing Curse handling, disabled worlds, and death or respawn commands. For example, one totem can keep everything, another can drop each item with a 5% chance, and a third can be disabled in the Nether.

There are two death-event details that are easy to miss:

- `setKeepInventory(true)` does not stop `getDrops()` from producing drops. Everkeep clears the drops when a totem triggers.
- `setKeepLevel(true)` does not stop experience from dropping. Everkeep also clears the death event’s dropped XP.

## Quick start

1. Stop the server.
2. Put `Everkeep-0.1.6.jar` into `plugins/`.
3. Start the server.
4. Edit `plugins/Everkeep/config.yml`.

A minimal config:

```yaml
totems:
  "&6Totem of Gold":
    id: "totem_gold"
    material: "CE:nhtotem_tutorial:totem_gold"
    drop-probability: 0.0
```

The `id` is optional, but it is worth setting. It lets you rename the totem later without breaking items that are already in player inventories.

Without CraftEngine, use a vanilla material:

```yaml
material: TOTEM_OF_UNDYING
```

Then reload and give a totem:

```text
/everkeep reload
/everkeep give Totem of Gold <player>
```

Totem names can contain spaces. If you leave out the player name, the command gives the totem to yourself.

## Upgrading from NHTotem

Everkeep 0.1.6 reads `plugins/NHTotem/config.yml` automatically and copies it to `plugins/Everkeep/config.yml`. Existing totem items keep working because the old PDC keys are still recognized.

`/nhtotem`, `/qcyreload`, and `/gettotem` still work, and the old permission nodes map to the new ones. They are compatibility paths for servers that are upgrading; the public docs only use the new commands.

## Compatibility

I have tested Everkeep on Paper 1.20.1, 1.21.4, 26.3, and 26.4, and on Purpur 1.20.1, 1.21.4, and 26.3. It is built against the Bukkit API, so Spigot should work too, but I have not run the same in-game death tests on Spigot. If something breaks there, please open an issue with the server version and the relevant part of your config.

Folia is not supported.

CraftEngine 26.9.2 was used for testing. ItemsAdder support uses reflection, so a major API change on their side may require an update here.

The plugin is Java 17 bytecode. Java 17 or newer is enough to run it, but Minecraft 26.1+ servers require Java 25 or newer.

## Commands

```text
/everkeep list
/everkeep give <totem> [player]
/everkeep reload
```

Permissions default to OP only. Players do not need a permission to trigger a totem.

## Chinese and English messages

The plugin ships with Chinese and English messages. The console uses `settings.language`, while players can get messages in their own client language:

```yaml
settings:
  language: zh_CN
  per-player-language: true
```

Chinese clients see Chinese feedback, English clients see English feedback. Turn off `per-player-language` to use one language for everyone. The files are copied to `plugins/Everkeep/lang/` so you can edit the wording.

## Custom items

```yaml
material: "CE:nhtotem_tutorial:totem_gold"
material: "IA:namespace:item_id"
```

The repository includes a CraftEngine pack with seven colored totem textures, item definitions, and seven example configs. You can use it as-is or replace the textures with your own. It is a starting point, not a full progression or economy system.

The pack namespace is still `nhtotem_tutorial`, so servers upgrading from the old version do not need to edit their configs.

## Links

- [Documentation](https://github.com/nowheresd/Everkeep/tree/main/docs)
- [CraftEngine tutorial pack](https://github.com/nowheresd/Everkeep/tree/main/docs/craftengine-tutorial/everkeep_tutorial)
- [Issues and feature requests](https://github.com/nowheresd/Everkeep/issues)
- [Latest release](https://github.com/nowheresd/Everkeep/releases/latest)

## License

Everkeep is released under the MIT License. Minecraft and the original Totem of Undying artwork belong to Mojang Studios. The totem-derived brand assets remain subject to their original rights.

---

NowHere Studios
