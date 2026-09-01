package gg.projects.rockpaperscissors.game.gui.findenemygui;


import net.kyori.adventure.text.Component;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import gg.projects.rockpaperscissors.config.file.GuiConfig;
import gg.projects.rockpaperscissors.config.model.GuiItemModel;
import gg.projects.rockpaperscissors.util.PlayerUtil;
import gg.projects.rockpaperscissors.util.TextUtil;
import xyz.xenondevs.invui.gui.Markers;
import xyz.xenondevs.invui.gui.Gui;
import xyz.xenondevs.invui.gui.PagedGui;
import xyz.xenondevs.invui.item.BoundItem;
import xyz.xenondevs.invui.item.Item;
import xyz.xenondevs.invui.item.ItemBuilder;
import xyz.xenondevs.invui.window.Window;

import java.util.List;
import java.util.Map;

public class FindEnemyGui {

    private final GuiConfig guiConfig;
    private final Economy economy;

    public FindEnemyGui(GuiConfig guiConfig, Economy economy) {
        this.guiConfig = guiConfig;
        this.economy = economy;
    }

    public void openGui(Player player, double gameBet) {
        Window.builder()
                .setTitle(TextUtil.formatMessage(guiConfig.getFindEnemyGuiModel().title()))
                .setUpperGui(buildGui(player, gameBet))
                .open(player);
    }

    private Gui buildGui(Player player,double gameBet) {
        Map<String, GuiItemModel> items = guiConfig.getFindEnemyGuiModel().items();
        Item border = Item.simple(new ItemBuilder(items.get("fillItem").material())
                .setName(TextUtil.formatMessage(items.get("fillItem").name())));

        return PagedGui.itemsBuilder()
                .setStructure(guiConfig.getFindEnemyGuiModel().structure().toArray(new String[0]))
                .addIngredient('x', Markers.CONTENT_LIST_SLOT_HORIZONTAL)
                .addIngredient('#', border)
                .addIngredient('<', createPageButton(false))
                .addIngredient('>', createPageButton(true))
                .setContent(getPlayersHeads(items,player, gameBet))
                .build();
    }

    private List<Item> getPlayersHeads(Map<String, GuiItemModel> items,Player playerTo,double gameBet){
        GuiItemModel playerHeadModel = items.get("playerHead");
        return Bukkit.getOnlinePlayers().stream()
                .filter( player -> !PlayerUtil.isVanished( player ) )
                .filter( player -> !player.hasPermission( "rps.noinclude" ) )
                .filter( player -> economy.getBalance( player ) >= gameBet )
                .filter( player -> !PlayerUtil.compare( player,playerTo ) )
                .map(player -> createPlayerHead(player, playerHeadModel, gameBet))
                .toList();
    }

    private Item createPlayerHead(Player opponent, GuiItemModel model, double gameBet) {
        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta skullMeta = (SkullMeta) head.getItemMeta();
        skullMeta.setOwningPlayer(opponent);
        head.setItemMeta(skullMeta);

        ItemBuilder builder = new ItemBuilder(head)
                .setName(TextUtil.formatMessage(TextUtil.replacePlaceholders(
                        model.name(), "{PLAYER}", opponent.getName())))
                .setLore(TextUtil.formatMessageList(model.lore(), "{PLAYER}", opponent.getName()));

        return Item.builder()
                .setItemProvider(builder)
                .addClickHandler(click -> click.player().performCommand(
                        "rps game " + gameBet + " " + opponent.getName()))
                .build();
    }

    private BoundItem.Builder<PagedGui<?>> createPageButton(boolean forward) {
        String key = forward ? "pageForward" : "pageBack";
        GuiItemModel model = guiConfig.getFindEnemyGuiModel().items().get(key);

        return BoundItem.pagedBuilder()
                .setItemProvider((viewer, gui) -> new ItemBuilder(model.material())
                        .setName(TextUtil.formatMessage(model.name()))
                        .setLore(formatPageLore(model, gui, forward)))
                .addClickHandler((item, gui, click) -> {
                    int newPage = gui.getPage() + (forward ? 1 : -1);
                    if (newPage >= 0 && newPage < gui.getPageCount()) {
                        gui.setPage(newPage);
                    }
                });
    }

    private List<Component> formatPageLore(GuiItemModel model, PagedGui<?> gui, boolean forward) {
        boolean canMove = forward ? gui.getPage() + 1 < gui.getPageCount() : gui.getPage() > 0;
        List<String> lore = canMove ? model.hasNextPageLore() : model.hasNotNextPageLore();
        int targetPage = gui.getPage() + (canMove && forward ? 2 : canMove ? 0 : 1);

        return TextUtil.formatMessageList(lore,
                "{CURRENT}", String.valueOf(targetPage),
                "{MAX}", String.valueOf(Math.max(gui.getPageCount(), 1)));
    }
}
