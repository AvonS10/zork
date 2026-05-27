package io.muzoo.ssc;

public class QuitCommand implements Command{
    public String name() {return "quit";}
    public String description() {return "exit the game";}
    public void execute(GameContext context, String args){
        context.out().println("Goodbye!");
        context.stop();
    }
}
