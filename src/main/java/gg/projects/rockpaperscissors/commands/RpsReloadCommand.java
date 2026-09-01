package gg.projects.rockpaperscissors.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import gg.projects.rockpaperscissors.Main;
import gg.projects.rockpaperscissors.config.FileManager;
import gg.projects.rockpaperscissors.config.Settings;
import gg.projects.rockpaperscissors.game.RpsGameManager;
import gg.projects.rockpaperscissors.util.PlayerUtil;

public class RpsReloadCommand implements CommandExecutor {
    private final FileManager fileManager;
    private final Settings settings = Settings.getInstance();
    private final Main plugin = Main.getInstance();

    public RpsReloadCommand(FileManager fileManager) {
        this.fileManager = fileManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if(sender.hasPermission("rps.admin.reload")){
            fileManager.reload();
            settings.load();
            RpsGameManager.getInstance().reloadResources();
            if(sender instanceof Player player){
                PlayerUtil.sendPrefixedMessage(player,settings.getSuccessfullyPluginReload());
            }else {
                plugin.getLogger().severe(settings.getSuccessfullyPluginReload());
            }


        }else {
            if(sender instanceof Player player){
                PlayerUtil.sendPrefixedMessage(player,settings.getNoPermission());
            }
        }
        return false;
    }
}
