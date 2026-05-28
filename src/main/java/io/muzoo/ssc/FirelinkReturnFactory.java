package io.muzoo.ssc;

import java.util.List;

public class FirelinkReturnFactory implements LevelFactory {
    @Override
    public Level create(){
        Room shrine = new Room("Firelink Shrine",
                "You return to the shrine. Three cinders of the Lords weigh in your pack. The sealed gateway " +
                        "hungers before you -- go north to offer them.");
        Room threshold = new Room("The Kiln Threshold",
                "The gateway grinds open; pale fire swallows you.");

        shrine.connectLocked(Direction.NORTH, threshold,
                new Lock(List.of("Cinders of Aldrich", "Cinders of the Watchers", "Cinders of the Twin Princes"),
                        "The gateway is sealed. It demands the three Cinders of the Lords."));

        return new Level("Firelink Shrine (Return)",
                "The Lords are unseated. Offer their cinders at the gateway and pass into the Kiln.",
                shrine, List.of(shrine, threshold),
                new ReachRoomObjective("The Kiln Threshold"));
    }
}