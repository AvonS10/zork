package io.muzoo.ssc;

import java.util.List;
import java.util.stream.Collectors;

public class RoomView {
    public void render(Room room, GameOutput out){
        out.println(room.getName());
        out.println(room.getDescription());

        List<Item> items = room.getItems();
        if (!items.isEmpty()){
            out.println("You see: " + items.stream().map(Item::getName).collect(Collectors.joining(", ")));
        }

        List<Monster> monsters = room.getLivingMonsters();
        if (!monsters.isEmpty()){
            out.println("Hostiles: " + monsters.stream().map(Monster::getName).collect(Collectors.joining(", ")));
        }
    }
}
