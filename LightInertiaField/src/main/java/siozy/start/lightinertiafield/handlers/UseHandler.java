package siozy.start.lightinertiafield.handlers;

import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.novasparkle.lunaspring.API.util.service.managers.NBTManager;
import siozy.start.lightinertiafield.config.Config;
import siozy.start.lightinertiafield.item.InertiaFieldItem;

import java.util.Collection;
import java.util.List;

public class UseHandler implements Listener {

    @EventHandler
    @SuppressWarnings("all")
    public void onUse(PlayerInteractEvent e) {
        Player player = e.getPlayer();
        ItemStack item = e.getItem();

        if (!InertiaFieldItem.isCustomItem(item)) return;
        if (player.hasCooldown(item.getType())) {
            Config.sendMessage(player, "onCooldown", "cooldown-%-" + player.getCooldown(item.getType()) / 20);
            return;
        }

        ConfigurationSection settingSections = Config.getSection("items." + NBTManager.getString(item, "lightinertiafield") + ".settings");
        Collection<Player> nearbyPlayers = player.getLocation().getNearbyPlayers(settingSections.getDouble("radius"));
        List<String> blockItems = settingSections.getStringList("blockItems");

        if (nearbyPlayers.size() < 1) {
            Config.sendMessage(player, "noPlayerNearBy");
            return;
        }

        for (String key : blockItems) {
            Material material = Material.getMaterial(key);
            if (material == null) return;
            ItemStack blockedItem = new ItemStack(material);
            nearbyPlayers.forEach(p -> {
                if (!p.equals(player)) {
                    p.setCooldown(blockedItem.getType(), settingSections.getInt("setItemCooldownTime") * 20);
                }
            });
        }

        nearbyPlayers.forEach(p -> {
            if (!p.equals(player)) {
                Config.sendMessage(p, "onPlayerUse", "player-%-" + player.getName(), "item-%-" + item.getItemMeta().getDisplayName());
            }
        });
        Config.sendMessage(player, "onUse", "item-%-" + item.getItemMeta().getDisplayName(), "nearbyPlayers-%-" + nearbyPlayers.stream().filter(p -> !p.equals(player)).count());
        player.setCooldown(item.getType(), settingSections.getInt("useCooldown") * 20);
        if (!settingSections.getBoolean("infinity")) item.setAmount(item.getAmount() -1);
    }
}
