package siozy.start.lightinertiafield;

import org.bukkit.plugin.java.JavaPlugin;
import org.novasparkle.lunaspring.API.commands.LunaExecutor;
import org.novasparkle.lunaspring.LunaPlugin;
import siozy.start.lightinertiafield.config.Config;
import siozy.start.lightinertiafield.handlers.UseHandler;

public final class LightInertiaField extends LunaPlugin {
    private static LightInertiaField instance;

    @Override
    public void onEnable() {
        instance = this;

        super.onEnable();

        Config.init();
        registerListeners(new UseHandler());
        LunaExecutor.initialize(this, "#.commands");

    }

    @Override
    public void onDisable() {
        super.onDisable();
        // Plugin shutdown logic
    }

    public static LightInertiaField getInstance() {
        return instance;
    }
}
