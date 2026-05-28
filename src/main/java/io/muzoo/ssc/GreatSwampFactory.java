package io.muzoo.ssc;

import java.util.List;

public class GreatSwampFactory implements LevelFactory {
    @Override
    public Level create(){
        Room woods = new Room("Crucifixion Woods",
                "A drowned forest of crosses; figures still hang from the trees.");
        Room marsh = new Room("The Poison Marsh",
                "Black water swallows your steps; something vast stirs beneath the surface.");
        Room keep = new Room("Ruined Keep",
                "A crumbled fortress where a sage once studied the deep arts.");

        woods.connect(Direction.SOUTH, marsh);
        marsh.connect(Direction.WEST, keep);

        woods.addMonster(new Monster("Sage's Devout", 14, 6, new BasicStrike(0.60)));
        woods.addItem(new Weapon("Sellsword Twinblades",
                "Paired blades that strike twice in a flurry -- light, but quick.", 5, 0.80, 2));

        marsh.addMonster(new Monster("Great Crab", 26, 9, new BasicStrike(0.45)));
        marsh.addMonster(new Monster("Madwoman", 16, 7, new BasicStrike(0.55)));

        keep.addMonster(new Monster("Sage's Devout", 14, 6, new BasicStrike(0.60)));
        keep.addItem(new Weapon("Crystal Sage's Rapier",
                "A precise thrusting sword humming with crystal sorcery.", 9, 0.90, 1));

        return new Level("The Great Swamp (Road of Sacrifices)",
                "The road sinks into a poisoned mire. Cut down all that festers here.",
                woods, List.of(woods, marsh, keep),
                new DefeatAllObjective());
    }
}