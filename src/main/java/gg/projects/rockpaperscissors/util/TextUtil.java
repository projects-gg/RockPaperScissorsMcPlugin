package gg.projects.rockpaperscissors.util;

import lombok.experimental.UtilityClass;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import gg.projects.rockpaperscissors.config.Settings;

import java.util.List;

@UtilityClass
public class TextUtil {

    private static final LegacyComponentSerializer LEGACY_SERIALIZER =
            LegacyComponentSerializer.legacyAmpersand();

    public static Component formatMessage(String text) {
        return LEGACY_SERIALIZER.deserialize(text == null ? "" : text);
    }

    public static Component formatMessageAndAddPrefix(String message){
        String prefixedMessage = Settings.getInstance().getPrefix() + message;
        return formatMessage(prefixedMessage);
    }

    public static String replacePlaceholders(String message, String... placeholders) {
        if (placeholders.length % 2 != 0) {
            throw new IllegalArgumentException("Placeholders must be supplied as key-value pairs");
        }
        for (int i = 0; i < placeholders.length; i += 2) {
            message = message.replace(placeholders[i], placeholders[i + 1]);
        }
        return message;
    }

    public static List<Component> formatMessageList(List<String> messages, String... placeholders) {
        return messages.stream()
                .map(message -> replacePlaceholders(message, placeholders))
                .map(TextUtil::formatMessage)
                .toList();
    }

    public static String extractLegacyActionLabel(String text) {
        int suffixStart = text == null ? -1 : text.indexOf("](");
        return suffixStart > 1 && text.startsWith("[") ? text.substring(1, suffixStart) : text;
    }
}
