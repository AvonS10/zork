package io.muzoo.ssc;

import java.util.List;

public class KilnLevelFactory implements LevelFactory{
    @Override
    public Level create(){
        Room ascent = new Room(
                "Kiln Ascent",
                "Ash drifts on a windless air. A vast ruin of fused thrones rises " +
                        "before you. The first flame burns to the north -- and so does its keeper.");
        Room flame = new Room(
                "The First Flame",
                "Heat unmade by time pours from the embers. A figure stands in the " +
                        "inferno, blade in hand, every Lord of Cinder in one shape.");

        ascent.connect(Direction.NORTH, flame);

        ascent.addItem(new Weapon(
                "Firelink Greatsword",
                "A coiled sword reforged, humming with cinder.", 12));
        flame.addMonster(new Monster("Soul of Cinder", 40, 6));

        return new Level(
                "Kiln of the First Flame",
                "The age of fire fades. One Lord remains -- the sum of all who came before.",
                ascent,
                List.of(ascent, flame),
                new DefeatBossObjective("Soul of Cinder"));
    }
}
