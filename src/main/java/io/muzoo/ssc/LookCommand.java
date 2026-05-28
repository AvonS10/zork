package io.muzoo.ssc;


import java.util.List;

public class LookCommand implements Command{

    private final RoomView view;

    public LookCommand(RoomView view){
        this.view = view;
    }

    public String name() {return "look";}
    public String description() {return "describe your current surroundings";}
    public void execute(GameContext context, String args){
        view.render(context.currentRoom(), context.out());
    }

    @Override public List<String> aliases() {return List.of("l", "see");}
}
