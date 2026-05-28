package io.muzoo.ssc;
import io.muzoo.ssc.assignment.tracker.SscAssignment;

import java.util.List;

public class Main extends SscAssignment {

    public static void main(String[] args) {
        GameOutput out = new ConsoleOutput();
        DiceRoller dice = new RandomDiceRoller();
        Combat combat = new Combat(dice);
        RoomView view = new RoomView();

        Player player = new Player("Wylder", 30, 5);
        List<Level> levels = List.of(
                new DungeonLevelFactory().create(),
                new CathedralLevelFactory().create(),
                new KilnLevelFactory().create()
        );

        CommandRegistry registry = new CommandRegistry();
        registry.register(new InfoCommand());
        registry.register(new LookCommand(view));
        registry.register(new GoCommand(view));
        registry.register(new TakeCommand());
        registry.register(new DropCommand());
        registry.register(new InventoryCommand());
        registry.register(new AttackCommand(combat));
        registry.register(new HelpCommand(registry));
        registry.register(new QuitCommand());

        new Game(out, player, levels, registry).run();
    }
}