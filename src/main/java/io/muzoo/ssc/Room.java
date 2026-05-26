package io.muzoo.ssc;

import java.util.EnumMap;
import java.util.Map;

public class Room {
    private final String name;
    private final String description;
    private final Map<Direction, Room> exits = new EnumMap<>(Direction.class);

    public Room(String name, String description){
        this.name = name;
        this.description = description;
    }

    public String getName(){
        return name;
    }

    public String getDescription(){
        return description;
    }

    public void connect(Direction dir, Room neighbor){
        this.exits.put(dir, neighbor);
        neighbor.exits.put(dir.opposite(), this);
    }

    public Room getExit(Direction dir){
        return exits.get(dir);
    }
}
