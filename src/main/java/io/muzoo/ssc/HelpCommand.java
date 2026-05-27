package io.muzoo.ssc;

public class HelpCommand implements Command{
    private final CommandRegistry registry;

    public HelpCommand(CommandRegistry registry){
        this.registry = registry;
    }

    public String name() {return "help";}
    public String description() {return "list available commands";}
    public void execute(GameContext context, String args){
        context.out().println("Available commands:");
        for (Command c : registry.all()){
            context.out().println("   " + c.name() + " - " + c.description());
        }
    }
}
