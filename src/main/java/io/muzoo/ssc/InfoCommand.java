package io.muzoo.ssc;

import java.util.List;

public class InfoCommand implements Command{
    public String name() {return "info";}
    public String description() {return "show your stats and where you are";}
    public void execute(GameContext context, String args){
        Player p = context.player();
        Room r = context.currentRoom();
        context.out().println(p.getName() + "   HP " + p.getHp() + "/" + p.getHpMax() + "   ATK " + p.getAttackPower());
        context.out().println(r.getName() + " - " + r.getDescription());
        context.out().println("Objective: " + context.currentObjective().describe());
    }

    @Override public List<String> aliases() {return List.of("stats");}
}
