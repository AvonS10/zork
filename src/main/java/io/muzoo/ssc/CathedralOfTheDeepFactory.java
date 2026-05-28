package io.muzoo.ssc;

import java.util.List;

public class CathedralOfTheDeepFactory implements LevelFactory {
    @Override
    public Level create(){
        Room approach = new Room("Cathedral Approach",
                "A cracked path between weathered tombs; the cathedral looms to the north.");
        Room nave = new Room("Grand Nave",
                "Vast and silent under dim arches; deacons murmur in the gloom.");
        Room cloister = new Room("Defiled Cloister",
                "A desecrated chamber. A Cathedral Knight stands guard, greatsword grounded.");

        approach.connect(Direction.NORTH, nave);
        nave.connect(Direction.EAST, cloister);

        approach.addMonster(new Monster("Grave Warden", 12, 6, new BasicStrike(0.60)));
        approach.addItem(new Weapon("Astora Straight Sword",
                "A finely-balanced blade, blessed in ages past.", 10, 0.85, 1));

        nave.addMonster(new Monster("Deacon of the Deep", 14, 5, new BasicStrike(0.50)));
        nave.addMonster(new Monster("Cathedral Evangelist", 16, 7, new BasicStrike(0.50)));

        cloister.addMonster(new Monster("Cathedral Knight", 22, 8, new BasicStrike(0.55)));
        cloister.addItem(new Weapon("Cathedral Knight Greatsword",
                "An enormous blade -- punishing when it connects, ponderous when it doesn't.", 16, 0.60, 1));

        return new Level("Cathedral of the Deep",
                "You enter a cathedral given over to the deep. Cleanse it of every last horror.",
                approach, List.of(approach, nave, cloister),
                new DefeatAllObjective());
    }
}