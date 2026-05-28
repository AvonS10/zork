package io.muzoo.ssc;

import java.util.List;

public class FirelinkAwakeningFactory implements LevelFactory {
    @Override
    public Level create(){
        Room shrine = new Room("Firelink Shrine",
                "A hushed shrine ringed by broken thrones; a bonfire smoulders at its heart. A great sealed gateway " +
                        "looms over three empty cinder-stands -- it will not yield, not yet. It seems that your only path now is east.");
        Room road = new Room("The Road Out",
                "The path winds down toward distant ruins. Your pilgrimage begins.");

        shrine.connect(Direction.EAST, road);

        shrine.addItem(new Weapon("Long Sword",
                "A reliable straight sword, well balanced for any hand.", 8, 0.85, 1));
        shrine.addItem(new Weapon("Battle Axe",
                "A heavy axe that bites deep -- when it lands.", 11, 0.70, 1));

        return new Level("Firelink Shrine (Awakening)",
                "You arrive at the shrine of the Lords of Cinder. Take up arms, then set out -- go east, to the road.",
                shrine, List.of(shrine, road),
                new ReachRoomObjective("The Road Out"));
    }
}
