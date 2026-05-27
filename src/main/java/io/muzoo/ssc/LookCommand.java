package io.muzoo.ssc;

import java.util.List;
import java.util.stream.Collectors;


public class LookCommand implements Command{
    public String name() {return "look";}
    public String description() {return "describe your current surroundings";}
    public void execute(GameContext context, String args){
        Room r = context.currentRoom();
        context.out().println(r.getName());
        context.out().println(r.getDescription());
        List<Item> items = r.getItems();
        if (!items.isEmpty()){
            String names = items.stream().map(Item::getName).collect(Collectors.joining(", "));
            context.out().println("You see: " + names);
        }

        List<Monster> monsters = r.getLivingMonsters();
        if (!monsters.isEmpty()){
            String names = monsters.stream().map(Monster::getName).collect(Collectors.joining(". "));
            context.out().println("Creatures: " + names);
        }
    }
}
