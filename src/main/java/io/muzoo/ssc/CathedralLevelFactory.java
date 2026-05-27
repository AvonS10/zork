package io.muzoo.ssc;

import java.util.List;

public class CathedralLevelFactory implements LevelFactory{
    @Override
    public Level create() {
        Room approach = new Room(
                "Cathedral Approach",
                "A cracked stone path winds between weathered tombs. The great " +
                        "cathedral looms to the north, its bronze doors hanging crooked.");
        Room nave = new Room(
                "Grand Nave",
                "Vast and silent, the nave stretches into dim arches. A throne " +
                        "lies to the east, long empty. The cracked doors gape south.");
        Room throne = new Room(
                "The Throne of Aldrich",
                "An obsidian throne stands cold in this small chamber. Something " +
                        "here demands its offering.");

        approach.connect(Direction.NORTH, nave);
        nave.connect(Direction.EAST, throne);

        nave.addItem(new Item(
                "Cinders of Aldrich",
                "Smouldering ash, bound in dark cloth. They thrum with cold power."));
        nave.addItem(new Weapon(
                "Astora Straight Sword",
                "A finely-balanced blade, blessed in ages past.", 8));
        nave.addMonster(new Monster("Deacon of the Deep", 15, 4));

        return new Level(
                "Cathedral of the Deep",
                "You step into a corrupted cathedral. The Lord's cinder must " +
                        "return to the throne.",
                approach,
                List.of(approach, nave, throne),
                new FetchItemObjective("Cinders of Aldrich", "The Throne of Aldrich"));
    }
}
