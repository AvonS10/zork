package io.muzoo.ssc;

import java.util.List;

public class DungeonLevelFactory implements LevelFactory{

    @Override
    public Level create(){
        Room cell = new Room(
                "Damp Cell",
                "A cramped old jail cell. Water drips somewhere in the dark. " +
                        "To the north, a heavy door blocks the way."
        );
        Room corridor = new Room(
                "Stone Corridor",
                "A narrow corridor of damp mossy stone. The cell lies back to the south."
        );
        cell.connect(Direction.NORTH, corridor);

        cell.addItem(new Item("Rusty Key", "A corroded iron key. It might still turn a lock."));
        corridor.addItem(new Weapon("Broken Sword", "A short sword with a broken blade. Better than fists.", 6));
        corridor.addMonster(new Monster("Ghoul", 12, 3));

        return new Level("The Dungeon", "You wake in a damp cell, your head pounding. You must escape somehow.",
                cell,
                List.of(cell, corridor),
                new DefeatAllObjective());
    }
}
