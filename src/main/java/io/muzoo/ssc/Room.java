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
    private final Map<Direction, Lock> locks = new EnumMap<>(Direction.class);
    private final List<Item> items = new ArrayList<>();
    private final List<Monster> monsters = new ArrayList<>();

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

    public void connectLocked(Direction dir, Room neighbor, Lock lock){
        connect(dir, neighbor);
        this.locks.put(dir, lock);
        neighbor.locks.put(dir.opposite(), lock);
    }

    public Room getExit(Direction dir){
        return exits.get(dir);
    }

    public Optional<Lock> getLock(Direction dir){
        return Optional.ofNullable(locks.get(dir));
    }

    public void addItem(Item item) {items.add(item);}
    public void removeItem(Item item) {items.remove(item);}
    public Optional<Item> findItem(String name){
        return Named.find(items, name);
    }
    public List<Item> getItems(){return Collections.unmodifiableList(items);}

    public void addMonster(Monster monster) {monsters.add(monster);}

    public List<Monster> getLivingMonsters(){
        List<Monster> alive = new ArrayList<>();
        for (Monster m : monsters){
            if (m.isAlive()) alive.add(m);
        }
        return Collections.unmodifiableList(alive);
    }

    public Optional<Monster> findLivingMonster(String name){
        return Named.find(getLivingMonsters(), name);
    }
}