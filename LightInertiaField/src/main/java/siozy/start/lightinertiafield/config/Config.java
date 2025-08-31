package siozy.start.lightinertiafield.config;

import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.novasparkle.lunaspring.API.configuration.IConfig;
import siozy.start.lightinertiafield.LightInertiaField;

import java.util.List;

public class Config {
    private static IConfig config;

    public static void init() {
        LightInertiaField.getInstance().saveDefaultConfig();
        config = new IConfig(LightInertiaField.getInstance());
    }

    public static void reload() {
        config.reload(LightInertiaField.getInstance());
    }

    public static void sendMessage(CommandSender sender, String id, String...rpl) {
        config.sendMessage(sender, id, rpl);
    }

    public static int getInt(String path) {
        return config.getInt(path);
    }

    public static String getString(String path) {
        return config.getString(path);
    }

    public static List<String> getStringList(String path) {
        return config.getStringList(path);
    }

    public static ConfigurationSection getSection(String path) {
        return config.getSection(path);
    }

}
