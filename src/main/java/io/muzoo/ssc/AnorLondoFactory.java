package io.muzoo.ssc;

import java.util.List;

public class AnorLondoFactory implements LevelFactory {
    @Override
    public Level create(){
        Room approach = new Room("Anor Londo Approach",
                "Moonlit silver halls, long abandoned; a spiral stair climbs to the cathedral's heart.");
        Room throne = new Room("Throne of the Saint",
                "Where gods once sat, a writhing mass devours the moonlight god.");

        approach.connect(Direction.NORTH, throne);

        throne.addMonster(new Monster("Aldrich", 48, 9,
                new CompositeRetaliation(List.of(
                        new Strike(0.60, 9, "Aldrich impales you on a soulspear", "Aldrich's spear scrapes past"),
                        new LifestealStrike(0.45, 6, "Aldrich's Lifehunt Scythe drinks your life", "Aldrich's scythe whistles wide"))),
                new Item("Cinders of Aldrich", "The cold cinder of a devoured Lord of Cinder.")));

        return new Level("Anor Londo (Tomb of the Saint)",
                "The silver city sleeps. In its heart, a saint feeds. Lay the Lord of Cinder low.",
                approach, List.of(approach, throne),
                new DefeatBossObjective("Aldrich"));
    }
}