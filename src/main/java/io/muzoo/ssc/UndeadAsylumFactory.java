package io.muzoo.ssc;

import java.util.List;

public class UndeadAsylumFactory implements LevelFactory {
    @Override
    public Level create(){
        Room cell = new Room("Asylum Cell",
                "A cramped stone cell, thick with the stink of rot. A dead hand at your feet still clutches a rusted key. The cell door lies to the north.");
        Room corridor = new Room("Asylum Corridor",
                "A dim corridor of broken flagstones. Somewhere in the dark, a hollow shambles toward you. Faint light seeps through from further north.");
        Room courtyard = new Room("Asylum Courtyard",
                "A vast ruined hall open to a grey, weeping sky. Something immense drops from above before the only exit.");

        cell.connectLocked(Direction.NORTH, corridor,
                new Lock(List.of("Dungeon Cell Key"), "The cell door is locked fast. You'll need a key."));
        corridor.connect(Direction.NORTH, courtyard);

        cell.addItem(new Item("Dungeon Cell Key",
                "A corroded iron key, prised from a dead man's grip."));
        corridor.addMonster(new Monster("Hollow Soldier", 10, 4, new BasicStrike(0.50)));
        courtyard.addMonster(new Monster("Asylum Demon", 32, 7, new BasicStrike(0.60)));

        return new Level("Undead Asylum",
                "You wake in a cell at the edge of the world, an Unkindled thing. Rise, and seek the fire.",
                cell, List.of(cell, corridor, courtyard),
                new DefeatBossObjective("Asylum Demon"));
    }
}