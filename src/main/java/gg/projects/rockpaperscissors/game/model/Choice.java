package gg.projects.rockpaperscissors.game.model;


import lombok.Getter;
import gg.projects.rockpaperscissors.Main;
import gg.projects.rockpaperscissors.config.Settings;
@Getter
public enum Choice {
    ROCK( Main.getInstance().getGuiConfig().getGuiGameRockName())
    ,PAPER(Main.getInstance().getGuiConfig().getGuiGamePaperName())
    ,SCISSORS(Main.getInstance().getGuiConfig().getGuiGameScissorsName());

    private final String name;

    Choice(String name) {
        this.name = name;
    }
}
