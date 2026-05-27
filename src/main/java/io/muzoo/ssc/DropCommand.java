package io.muzoo.ssc;

import java.util.Optional;

public class DropCommand implements Command{
    public String name(){return "drop";}
    public String description() {return "drop an item from your inventory";}
    public void execute(GameContext context, String args){
        if (args.isBlank()){
            context.out().println("Drop what?");
            return;
        }
        Player player = context.player();
        Optional<Item> found = player.findItem(args);
        if (found.isEmpty()){
            context.out().println("You're not carrying any \"" + args.trim() + "\".");
            return;
        }
        Item item = found.get();
        player.removeItem(item);
        context.currentRoom().addItem(item);
        context.out().println("You dropped the " + item.getName() + ".");
    }
}
