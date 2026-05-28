package io.muzoo.ssc;

import java.util.List;

public class HelpCommand implements Command{
    private final CommandRegistry registry;

    public HelpCommand(CommandRegistry registry){
        this.registry = registry;
    }

    public String name() {return "help";}
    public String description() {return "list available commands";}

    @Override public List<String> aliases() {return List.of("h", "?");}

    public void execute(GameContext context, String args){
        context.out().println("Available commands:");
        for (Command c : registry.all()){
            String line = "   " + c.name();
            if (!c.aliases().isEmpty()){
                line += " (" + String.join(", ", c.aliases()) + ")";
            }
            line += " - " + c.description();
            context.out().println(line);
        }
    }
}
