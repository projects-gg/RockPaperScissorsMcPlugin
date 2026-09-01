package gg.projects.rockpaperscissors.waitingroom.impl;

import org.bukkit.scheduler.BukkitRunnable;
import gg.projects.rockpaperscissors.Main;
import gg.projects.rockpaperscissors.config.Settings;
import gg.projects.rockpaperscissors.game.RpsGame;
import gg.projects.rockpaperscissors.game.model.RpsPlayer;
import gg.projects.rockpaperscissors.waitingroom.model.Waiter;
import gg.projects.rockpaperscissors.waitingroom.model.WaitingRoom;


public class RpsChooseWaitingRoom extends WaitingRoom {
    private final int duration = Settings.getInstance().getChooseTime();
    @Override
    public void addWaiter(Waiter waiter) {
        waiters.add(waiter);

        RpsGame rpsGame = (RpsGame) waiter.getInstance();

        new BukkitRunnable() {
            @Override
            public void run() {
                if(waiters.contains(waiter)) {
                    removeWaiter(waiter);
                    RpsPlayer losser;
                    //founds player who didn't choose
                    if(rpsGame.getInitiator().getChoice() == null){
                        losser = rpsGame.getInitiator();
                    }else {
                        losser = rpsGame.getOpponent();
                    }
                    losser.getPlayer().closeInventory();
                }
            }
        }.runTaskLater(Main.getInstance(),duration*20L);
    }
}