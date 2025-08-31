package siozy.start.lightinertiafield.item;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import org.novasparkle.lunaspring.API.menus.items.NonMenuItem;
import org.novasparkle.lunaspring.API.util.service.managers.NBTManager;
import siozy.start.lightinertiafield.config.Config;

public class InertiaFieldItem extends NonMenuItem {
    private final String id;
    public InertiaFieldItem(ConfigurationSection section) {
        super(section);
        this.id = section.getName();
        NBTManager.setString(this.getItemStack(), "lightinertiafield", id);
    }

    public static InertiaFieldItem createItem(String id) {
        return new InertiaFieldItem(Config.getSection("items." + id));
    }

    public static boolean isCustomItem(ItemStack itemStack) {
        return itemStack != null && !itemStack.getType().isAir() && NBTManager.hasTag(itemStack, "lightinertiafield");
    }
}
