package io.muzoo.ssc;

import java.util.List;

public class QuitCommand implements Command{
    public String name() {return "quit";}
    public String description() {return "exit the game";}
    public void execute(GameContext context, String args){
        context.out().println("Goodbye!");
        context.stop();
    }

    @Override public List<String> aliases() {return List.of("q", "exit");}
}
