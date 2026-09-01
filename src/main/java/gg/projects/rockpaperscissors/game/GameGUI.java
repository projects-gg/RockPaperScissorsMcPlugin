package gg.projects.rockpaperscissors.game;

import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import gg.projects.rockpaperscissors.config.file.GuiConfig;
import gg.projects.rockpaperscissors.inventoryholder.RpsMenuInventoryHolder;
import gg.projects.rockpaperscissors.util.ItemUtil;
import gg.projects.rockpaperscissors.util.TextUtil;

public class GameGUI {

    private final GuiConfig guiConfig;

    @Getter
    private Inventory gameInventory;

    private ItemStack rock;
    private ItemStack paper;
    private ItemStack scissors;
    private ItemStack fillItem;


    public GameGUI(GuiConfig guiConfig) {
        this.guiConfig = guiConfig;
        load();
    }

    public void load(){
        loadItemStacks();
        loadInventory();
    }


    private void loadInventory(){
        gameInventory = Bukkit.createInventory(new RpsMenuInventoryHolder(), 27,
                TextUtil.formatMessage(guiConfig.getGuiGameTitle()));
        gameInventory.setItem(11,rock);
        gameInventory.setItem(13,paper);
        gameInventory.setItem(15,scissors);
        for (int i = 0; i < gameInventory.getSize(); i++) {
            if (gameInventory.getItem(i) == null) {
                gameInventory.setItem(i, fillItem);
            }
        }
    }

    private void loadItemStacks(){
        rock = loadItemStack("rock");
        paper = loadItemStack("paper");
        scissors = loadItemStack("scissors");
        fillItem = loadItemStack("fillItem");
    }

    private ItemStack loadItemStack(String itemConfigOptionName){
        Material material = ItemUtil.getMaterialOf(
                (String)guiConfig.getByPath("gui.game." + itemConfigOptionName + ".material"));
        ItemStack itemStack = new ItemStack(material,1);
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        itemMeta.itemName(TextUtil.formatMessage(
                (String) guiConfig.getByPath("gui.game." + itemConfigOptionName + ".name")));
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

}
