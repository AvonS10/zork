package io.muzoo.ssc;

import java.util.Optional;

public class GoCommand implements Command{
    private final RoomView view;
    private static final int REGEN_PER_MOVE = 2;

    public GoCommand(RoomView view){
        this.view = view;
    }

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

        Optional<Lock> lock = context.currentRoom().getLock(dir);
        if (lock.isPresent() && !lock.get().isUnlocked()){
            Lock l = lock.get();
            if (!l.canOpen(context.player())){
                context.out().println(l.lockedMessage());
                return;
            }
            l.open(context.player());
            context.out().println("The way opens.");
        }

        context.moveTo(next);
        context.player().heal(REGEN_PER_MOVE);
        view.render(next, context.out());
    }
}