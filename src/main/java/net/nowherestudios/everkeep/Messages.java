package net.nowherestudios.everkeep;

import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * 玩家和命令消息的多语言文件。
 *
 * <p>当前提供 zh_CN 和 en_US 两种语言。默认语言由 config.yml 的
 * settings.language 决定；开启 per-player-language 后，玩家会按客户端语言
 * 选择中文或英文，控制台始终使用默认语言。</p>
 */
final class Messages {

    private static final String ZH = "zh_CN";
    private static final String EN = "en_US";

    private final Plugin plugin;
    private final Map<String, YamlConfiguration> locales = new HashMap<>();
    private String defaultLocale = ZH;
    private boolean perPlayerLanguage = true;

    Messages(Plugin plugin) {
        this.plugin = plugin;
        saveDefaults();
        reload();
    }

    void setDefault(String raw) {
        this.defaultLocale = normalize(raw, ZH);
    }

    void setPerPlayerLanguage(boolean perPlayerLanguage) {
        this.perPlayerLanguage = perPlayerLanguage;
    }

    void reload() {
        locales.clear();
        for (String locale : new String[]{ZH, EN}) {
            File file = new File(plugin.getDataFolder(), "lang/" + locale + ".yml");
            YamlConfiguration config = new YamlConfiguration();
            try {
                if (file.isFile()) {
                    config.load(file);
                } else {
                    try (InputStream stream = plugin.getResource("lang/" + locale + ".yml")) {
                        if (stream != null) {
                            config.load(new InputStreamReader(stream, StandardCharsets.UTF_8));
                        }
                    }
                }
            } catch (Exception exception) {
                plugin.getLogger().warning("无法读取语言文件 " + locale + ": " + exception.getMessage());
            }
            locales.put(locale, config);
        }
    }

    void send(CommandSender sender, String key, String... replacements) {
        String locale = resolve(sender);
        String text = format(locale, key, replacements);
        sender.sendMessage(text);
    }

    String plainDefault(String key, String... replacements) {
        return ChatColor.stripColor(format(defaultLocale, key, replacements));
    }

    private String format(String locale, String key, String... replacements) {
        YamlConfiguration config = locales.get(locale);
        if (config == null) {
            config = locales.get(EN);
        }
        String value = config == null ? null : config.getString(key);
        if (value == null) {
            YamlConfiguration fallback = locales.get(EN);
            value = fallback == null ? key : fallback.getString(key, key);
        }
        if (value == null) {
            value = key;
        }
        for (int i = 0; i + 1 < replacements.length; i += 2) {
            value = value.replace("{" + replacements[i] + "}", replacements[i + 1]);
        }
        String prefix = config == null ? "" : config.getString("prefix", "");
        return Text.color(prefix + value);
    }

    private String resolve(CommandSender sender) {
        if (!perPlayerLanguage || !(sender instanceof Player)) {
            return defaultLocale;
        }
        String raw = ((Player) sender).getLocale();
        return normalize(raw, defaultLocale);
    }

    private static String normalize(String raw, String fallback) {
        if (raw == null) {
            return fallback;
        }
        String value = raw.toLowerCase(Locale.ROOT);
        if (value.startsWith("zh")) {
            return ZH;
        }
        if (value.startsWith("en")) {
            return EN;
        }
        return fallback;
    }

    private void saveDefaults() {
        File directory = new File(plugin.getDataFolder(), "lang");
        if (!directory.isDirectory() && !directory.mkdirs()) {
            plugin.getLogger().warning("无法创建语言文件夹: " + directory);
            return;
        }
        for (String locale : new String[]{ZH, EN}) {
            File file = new File(directory, locale + ".yml");
            if (!file.isFile()) {
                try {
                    plugin.saveResource("lang/" + locale + ".yml", false);
                } catch (Exception exception) {
                    plugin.getLogger().warning("无法保存语言文件 " + locale + ": " + exception.getMessage());
                }
            }
        }
    }
}
