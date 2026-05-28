package io.muzoo.ssc;

import java.util.List;

public class FarronKeepFactory implements LevelFactory {
    @Override
    public Level create(){
        Room perimeter = new Room("Farron Perimeter",
                "A foul bog beneath a ruined keep; the air reeks of rot.");
        Room tomb = new Room("The Watchers' Tomb",
                "A circular hall of slain warriors. One rises -- then another -- blades drawn.");

        perimeter.connect(Direction.NORTH, tomb);

        tomb.addMonster(new Monster("Abyss Watchers", 58, 7,
                new CompositeRetaliation(List.of(
                        new Strike(0.60, 6, "An Abyss Watcher slashes across your guard", "A Watcher's blade rings off stone"),
                        new Strike(0.60, 6, "A second Watcher lunges from your flank", "The second Watcher overreaches"),
                        new Strike(0.70, 11, "The Red-Eyed Abyss Watcher delivers a savage, leading blow", "The Red-Eyed Watcher's strike goes wide"))),
                new Item("Cinders of the Watchers", "The cinder of the Lords' own Legion, bound in restless ash.")));

        return new Level("Farron Keep",
                "Into the Undead Legion's grave. The Watchers will not let you pass unblooded.",
                perimeter, List.of(perimeter, tomb),
                new DefeatBossObjective("Abyss Watchers"));
    }
}