package io.muzoo.ssc;

public class LookCommand implements Command{
    public String name() {return "look";}
    public String description() {return "describe your current surroundings";}
    public void execute(GameContext context, String args){
        Room r = context.currentRoom();
        context.out().println(r.getName());
        context.out().println(r.getDescription());
    }
}
