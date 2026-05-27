package io.muzoo.ssc;

import java.util.List;
import java.util.Optional;

public class AttackCommand implements Command {
    private final Combat combat;

    public AttackCommand(Combat combat){
        this.combat = combat;
    }

    public String name() {return "attack";}
    public String description() {return "attack a monster (e.g. 'attack golem with battle axe')";}

    public void execute(GameContext context, String args){
        String[] parts = args.split("(?i)\\bwith\\b", 2);
        if (parts.length < 2){
            context.out().println("Attack how? Try: attack <monster> with <weapon>.");
            return;
        }

        String monsterName = parts[0].trim();
        String weaponName = parts[1].trim();
        if (weaponName.isEmpty()){
            context.out().println("Attack with what? Name a weapon you're carrying.");
            return;
        }

        Optional<Item> held = context.player().findItem(weaponName);
        if (held.isEmpty()){
            context.out().println("You're not carrying any \"" + weaponName + "\".");
            return;
        }

        if (!(held.get() instanceof Weapon weapon)){
            context.out().println("You can't fight with the " + held.get().getName() + " -- it isn't a weapon.");
            return;
        }

        Optional<Monster> target = resolveTarget(context, monsterName);
        if (target.isEmpty()){
            return;
        }

        combat.resolveRound(context.player(), target.get(), weapon, context.out());
        if (!context.player().isAlive()){
            context.out().println("You collapse, lifeless. Your adventure ends here...");
            context.stop();
        }
    }

    private Optional<Monster> resolveTarget(GameContext context, String monsterName){
        Room room = context.currentRoom();
        if (!monsterName.isEmpty()){
            Optional<Monster> named = room.findLivingMonster(monsterName);
            if (named.isEmpty()){
                context.out().println("There's no \"" + monsterName + "\" here to attack.");
            }
            return named;
        }
        List<Monster> living = room.getLivingMonsters();
        if (living.isEmpty()){
            context.out().println("There's nothing here to attack.");
            return Optional.empty();
        }
        if (living.size() > 1){
            context.out().println("Which one? Several monsters are here -- name your target.");
            return Optional.empty();
        }
        return Optional.of(living.get(0));
    }


}
