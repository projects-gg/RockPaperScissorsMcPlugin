package gg.projects.rockpaperscissors.commands;


import net.milkbowl.vault.economy.Economy;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import gg.projects.rockpaperscissors.api.timsixth.ParentCommand;
import gg.projects.rockpaperscissors.commands.rpssubcommands.RpsAcceptSubCommand;
import gg.projects.rockpaperscissors.commands.rpssubcommands.RpsGameSubCommand;
import gg.projects.rockpaperscissors.commands.rpssubcommands.RpsToggleInviteSubCommand;
import gg.projects.rockpaperscissors.config.Settings;
import gg.projects.rockpaperscissors.game.RequestManager;
import gg.projects.rockpaperscissors.game.gui.findenemygui.FindEnemyGui;
import gg.projects.rockpaperscissors.util.PlayerUtil;


public class RpsCommand extends ParentCommand {
    private final boolean vault;

    public RpsCommand(Economy economy, RequestManager requestManager, boolean vault, FindEnemyGui findEnemyGui) {
        super("", true, true, false);
        this.vault = vault;

        getSubCommands().add(new RpsGameSubCommand(economy,requestManager,vault,findEnemyGui));
        getSubCommands().add(new RpsAcceptSubCommand(economy,requestManager,vault));
        getSubCommands().add(new RpsToggleInviteSubCommand(vault));
    }

    @Override
    protected boolean executeCommand(CommandSender sender, String[] args) {
        Player player = (Player) sender;
        if(!vault)
            PlayerUtil.sendPrefixedMessage(player, Settings.getInstance().getNoVaultDependency());
        else
            PlayerUtil.sendMessageList(player, Settings.getInstance().getDescriptionCommand());

        return false;
    }
}
