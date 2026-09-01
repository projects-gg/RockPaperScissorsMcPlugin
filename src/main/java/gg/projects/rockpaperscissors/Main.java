package gg.projects.rockpaperscissors;

import org.bukkit.plugin.java.JavaPlugin;

import lombok.Getter;
import net.milkbowl.vault.economy.Economy;
import org.bstats.bukkit.Metrics;
import org.bukkit.plugin.RegisteredServiceProvider;
import gg.projects.rockpaperscissors.commands.RpsCommand;
import gg.projects.rockpaperscissors.commands.RpsReloadCommand;
import gg.projects.rockpaperscissors.commands.RpsTabCompleter;
import gg.projects.rockpaperscissors.config.FileManager;
import gg.projects.rockpaperscissors.config.file.GuiConfig;
import gg.projects.rockpaperscissors.game.RequestManager;
import gg.projects.rockpaperscissors.game.gui.findenemygui.FindEnemyGui;
import gg.projects.rockpaperscissors.listener.InventoryClickListener;
import gg.projects.rockpaperscissors.listener.InventoryCloseListener;
import gg.projects.rockpaperscissors.waitingroom.WaitingRoomManager;

@Getter
public final class Main extends JavaPlugin {
    private static final int BSTATS_PLUGIN_ID = 22697;

    @Getter
    private static Main instance;
    private Economy economy;
    private WaitingRoomManager waitingRoomManager;
    private RequestManager  requestManager;
    private boolean vault = true;
    private FindEnemyGui findEnemyGui;
    private FileManager fileManager;
    private GuiConfig guiConfig;

    @Override
    public void onEnable() {
        instance = this;

        if (!setupEconomy()) {
            getLogger().severe("No Vault dependency found! Economy features are disabled.");
            vault = false;
        }

        initConfiguration();
        initGuis();
        initManagers();
        registerListener();
        registerCommand();
        registerTabCompleter();
        new Metrics(this, BSTATS_PLUGIN_ID);
    }

    @Override
    public void reloadConfig() {
        super.reloadConfig();
        saveDefaultConfig();
        getConfig().options().copyDefaults(true);
        saveConfig();
    }


    private void initGuis(){
        findEnemyGui = new FindEnemyGui(guiConfig,economy);
    }

    private void initConfiguration() {
        getConfig().options().copyDefaults(true);
        saveConfig();
        fileManager = new FileManager(this);
        guiConfig = new GuiConfig(fileManager);

    }

    private void initManagers(){
        waitingRoomManager = new WaitingRoomManager();
        requestManager = new RequestManager();
    }

    private void registerListener(){
        getServer().getPluginManager().registerEvents(new InventoryClickListener(),this);
        getServer().getPluginManager().registerEvents(new InventoryCloseListener(),this);
    }

    private void registerTabCompleter(){
        this.getCommand("rps").setTabCompleter(new RpsTabCompleter());
    }

    private void registerCommand(){
        this.getCommand("rps").setExecutor(new RpsCommand(economy,requestManager,vault,findEnemyGui));
        this.getCommand("rpsreload").setExecutor(new RpsReloadCommand(fileManager));
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        }
        economy = rsp.getProvider();
        return true;
    }

}
