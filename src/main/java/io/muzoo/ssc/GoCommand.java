package io.muzoo.ssc;

import java.util.Optional;

public class GoCommand implements Command{
    public String name() {return "go";}
    public String description() {return "move north/east/south/west (e.g. 'go north')";}
    public void execute(GameContext context, String args){
        Optional<Direction> parsed = Direction.from(args);
        if (parsed.isEmpty()){
            context.out().println("Go where? Try: go north / east / south / west.");
            return;
        }

        Direction dir = parsed.get();
        Room next = context.currentRoom().getExit(dir);
        if (next == null){
            context.out().println("You can't go " + dir.name().toLowerCase() + " from here.");
            return;
        }
        context.moveTo(next);
        context.out().println(next.getName());
        context.out().println(next.getDescription());
    }
}
