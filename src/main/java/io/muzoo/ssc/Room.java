package io.muzoo.ssc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Room {
    private final String name;
    private final String description;
    private final Map<Direction, Room> exits = new EnumMap<>(Direction.class);
    private final List<Item> items = new ArrayList<>();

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

    public void addItem(Item item) {items.add(item);}
    public void removeItem(Item item) {items.remove(item);}
    public Optional<Item> findItem(String name){
        for (Item item : items){
            if (item.matches(name)){
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }
    public List<Item> getItems(){return Collections.unmodifiableList(items);}
}
