package gg.projects.rockpaperscissors.datatransporter;

import lombok.Builder;
import lombok.Data;
import gg.projects.rockpaperscissors.game.RpsGame;
import gg.projects.rockpaperscissors.game.model.RpsPlayer;

@Data
@Builder
public class GameResult {
    private final RpsGame rpsGame;
    private final RpsPlayer winner;
    private final RpsPlayer loser;
}
