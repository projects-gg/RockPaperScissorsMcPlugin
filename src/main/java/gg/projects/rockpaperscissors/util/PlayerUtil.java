package gg.projects.rockpaperscissors.util;

import lombok.experimental.UtilityClass;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.metadata.MetadataValue;

import java.util.List;

@UtilityClass
public class PlayerUtil {


    public static boolean isPlayerOffline(String nick){
        return Bukkit.getPlayerExact(nick) == null;
    }

    public static boolean compare(Player player1, Player player2){
        return player1.getUniqueId().equals(player2.getUniqueId());
    }


    public static void sendPrefixedMessage(Player player, String message, String... placeholders){
        String messageWithPlaceholders = TextUtil.replacePlaceholders(message,placeholders);
        player.sendMessage(TextUtil.formatMessageAndAddPrefix(messageWithPlaceholders));
    }

    public static void sendMessageList(Player player, List<String> messages, String... placeholders){
        for(String line : messages){
            String lineWithPlaceholders = TextUtil.replacePlaceholders(line,placeholders);
            player.sendMessage(TextUtil.formatMessage(lineWithPlaceholders));
        }
    }

    public boolean isVanished(final Player player) {
        final List<MetadataValue> list = player.getMetadata("vanished");
        for (MetadataValue value : list) {
            if (value.asBoolean()) {
                return true;
            }
        }
        return false;
    }

}
