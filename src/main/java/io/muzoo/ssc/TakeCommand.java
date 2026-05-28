package io.muzoo.ssc;

import java.util.List;
import java.util.Optional;

public class TakeCommand implements Command{
    public String name() {return "take";}
    public String description() {return "pick up an item (e.g. 'take broken sword')";}
    public void execute(GameContext context, String args) {
        if (args.isBlank()) {
            context.out().println("Take what?");
            return;
        }
        Room room = context.currentRoom();
        Optional<Item> found = room.findItem(args);
        if (found.isEmpty()) {
            context.out().println("There's no \"" + args.trim() + "\" here to take.");
            return;
        }
        Item item = found.get();
        room.removeItem(item);
        context.player().addItem(item);
        context.out().println("You took the " + item.getName() + ".");
    }

    @Override public List<String> aliases() {return List.of("get", "grab");}
}
