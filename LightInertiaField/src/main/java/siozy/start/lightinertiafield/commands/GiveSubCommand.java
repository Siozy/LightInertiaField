package siozy.start.lightinertiafield.commands;

import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.novasparkle.lunaspring.API.commands.LunaCompleter;
import org.novasparkle.lunaspring.API.commands.annotations.Check;
import org.novasparkle.lunaspring.API.commands.annotations.SubCommand;
import org.novasparkle.lunaspring.API.util.service.managers.NBTManager;
import org.novasparkle.lunaspring.API.util.utilities.LunaMath;
import org.novasparkle.lunaspring.API.util.utilities.Utils;
import siozy.start.lightinertiafield.config.Config;
import siozy.start.lightinertiafield.item.InertiaFieldItem;

import java.util.List;

@SubCommand(appliedCommand = "lightinertiafield", commandIdentifiers = "give")
@Check(permissions = "#.give", flags = {})
public class GiveSubCommand implements LunaCompleter {
    // /lightinertiafield give [player] [id] *[amount]*
    @Override
    public List<String> tabComplete(CommandSender commandSender, List<String> list) {
        if (list.size() == 1) return Utils.getPlayerNicks(list.get(0));
        if (list.size() == 2) return Utils.tabCompleterFiltering(Config.getSection("items").getKeys(false), list.get(1));
        if (list.size() == 3) return List.of("1", "2", "<колво>");

        return null;
    }

    @Override
    public void invoke(CommandSender commandSender, String[] strings) {
        if (strings.length < 3) {
            Config.sendMessage(commandSender, "noArgs");
            return;
        }

        OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayerIfCached(strings[1]);
        String id = strings[2];

        if (offlinePlayer == null) {
            Config.sendMessage(commandSender, "playerNotFound", "input-%-" + strings[1]);
            return;
        }

        InertiaFieldItem item = InertiaFieldItem.createItem(id);
        int amount = LunaMath.toInt(strings[3]);

        if (strings.length == 4) item.setAmount(amount);
        Player player = offlinePlayer.getPlayer();

        assert player != null;
        item.give(player);
        Config.sendMessage(commandSender, "successGive", "item-%-" + item.getDisplayName(), "player-%-" + player.getName(), "amount-%-" + (strings.length == 4 ? amount : 1));
        Config.sendMessage(player, "onGet", "item-%-" + item.getDisplayName(), "amount-%-" + (strings.length == 4 ? amount : 1));
    }
}
