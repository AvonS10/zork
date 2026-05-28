package io.muzoo.ssc;

import java.util.List;

public class InventoryCommand implements Command{
    public String name() {return "inventory";}
    public String description() {return "list what you're carrying";}
    public void execute(GameContext context, String args){
        List<Item> held = context.player().getInventory();
        if (held.isEmpty()){
            context.out().println("You aren't carrying anything.");
            return;
        }
        context.out().println("You are carrying:");
        for (Item item : held){
            context.out().println("   " + item.getName() + " - " + item.getDescription());
        }
    }

    @Override public List<String> aliases() {return List.of("i", "inv");}
}
