package io.muzoo.ssc;

import java.util.List;

public class LothricCastleFactory implements LevelFactory {
    @Override
    public Level create(){
        Room walls = new Room("Castle Walls",
                "High ramparts swept by cold wind; knights in blue stand watch.");
        Room roost = new Room("The Dragon Roost",
                "Scorched battlements; a winged knight guards the ascent.");
        Room archives = new Room("Grand Archives Landing",
                "Endless shelves of forgotten lore, and something twisted nesting among them.");

        walls.connect(Direction.NORTH, roost);
        roost.connect(Direction.EAST, archives);

        walls.addMonster(new Monster("Lothric Knight", 24, 9, new BasicStrike(0.60)));
        walls.addItem(new Weapon("Lothric Knight Sword",
                "A strong, well-tempered straight sword of the royal guard.", 12, 0.82, 1));

        roost.addMonster(new Monster("Winged Knight", 30, 11, new BasicStrike(0.50)));

        archives.addMonster(new Monster("Pus of Man", 20, 8, new BasicStrike(0.55)));
        archives.addItem(new Weapon("Winged Knight Twinaxes",
                "Twin axes that whirl in a swingy two-hit storm.", 7, 0.70, 2));

        return new Level("Lothric Castle",
                "The high castle of the last royals. Clear the walls and the roost above.",
                walls, List.of(walls, roost, archives),
                new DefeatAllObjective());
    }
}