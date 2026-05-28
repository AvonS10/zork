package io.muzoo.ssc;

import java.util.List;

public class ThroneOfLothricFactory implements LevelFactory {
    @Override
    public Level create(){
        Room path = new Room("Path to the Throne",
                "A bridge of white feathers leads to the princes' hall.");
        Room throne = new Room("Throne of Lothric",
                "Two brothers wait upon a shared throne -- one bearing a greatsword, one a frail caster.");

        path.connect(Direction.NORTH, throne);

        throne.addMonster(new Monster("Twin Princes", 70, 10,
                new CompositeRetaliation(List.of(
                        new Strike(0.60, 12, "Lorian, the Elder Prince, sweeps his flaming greatsword", "Lorian's greatsword crashes down beside you"),
                        new HealSelf(8, "Lothric, the Younger Prince, weaves a healing miracle -- the princes' wounds knit shut"))),
                new Item("Cinders of the Twin Princes", "The last Lords of Cinder, reduced to a single shared ember.")));

        return new Level("Throne of Lothric",
                "The final heirs refused the throne. Take from them what the fire demands.",
                path, List.of(path, throne),
                new DefeatBossObjective("Twin Princes"));
    }
}