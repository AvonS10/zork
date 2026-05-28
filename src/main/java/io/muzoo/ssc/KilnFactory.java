package io.muzoo.ssc;

import java.util.List;

public class KilnFactory implements LevelFactory {
    private final DiceRoller dice;

    public KilnFactory(DiceRoller dice){
        this.dice = dice;
    }

    @Override
    public Level create(){
        Room ascent = new Room("Kiln Ascent",
                "Ash drifts on dead air over fused thrones. The First Flame burns beyond, to the north.");
        Room flame = new Room("The First Flame",
                "Heat unmade by time. A figure rises from the embers -- the sum of every Lord who came before.");

        ascent.connect(Direction.NORTH, flame);

        ascent.addItem(new Weapon("Firelink Greatsword",
                "A coiled sword reforged, humming with cinder.", 16, 0.70, 1));

        flame.addMonster(new Monster("Soul of Cinder", 90, 12,
                new RandomRetaliation(List.of(
                        new Strike(0.65, 14, "Soul of Cinder cleaves with the Firelink Greatsword", "Soul of Cinder's blade carves empty air"),
                        new Strike(0.60, 16, "Soul of Cinder looses a Crystal Soul Spear", "the Crystal Soul Spear streaks past you"),
                        new Strike(0.60, 15, "Soul of Cinder hurls a Great Fireball", "the Great Fireball roars wide"),
                        new MultiStrike(6, 0.35, 5, "A Sunlight Spear plummets from the heavens and strikes you", "a Sunlight Spear shatters on the ash beside you")),
                        dice)));

        String outro = "\n========================================\n"
                + "            THE FIRE IS LINKED.\n"
                + "   Dark Souls III -- you have prevailed,\n"
                + "               Ashen One.\n"
                + "========================================";

        return new Level("Kiln of the First Flame",
                "The age of fire fades. One Lord remains -- the sum of all who came before.",
                ascent, List.of(ascent, flame),
                new DefeatBossObjective("Soul of Cinder"),
                outro);
    }
}