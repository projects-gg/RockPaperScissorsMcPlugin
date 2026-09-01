package gg.projects.rockpaperscissors.waitingroom;

import lombok.Getter;
import gg.projects.rockpaperscissors.waitingroom.impl.RpsChooseWaitingRoom;
import gg.projects.rockpaperscissors.waitingroom.model.WaitingRoom;

@Getter
public class WaitingRoomManager {
    private final WaitingRoom rpsChooseWR = new RpsChooseWaitingRoom();
}
