package io.muzoo.ssc;
import io.muzoo.ssc.assignment.tracker.SscAssignment;

import java.util.List;

public class Main extends SscAssignment {

    public static void main(String[] args) {
        GameOutput out = new ConsoleOutput();
        DiceRoller dice = new RandomDiceRoller();
        Combat combat = new Combat(dice);
        RoomView view = new RoomView();

        Player player = new Player("Ashen One", 45, 5);
        player.addItem(new Weapon("Broken Straight Sword",
                "A shattered blade, barely more than a hilt. It will have to do.", 5, 0.90, 1));

        List<Level> levels = List.of(
                new UndeadAsylumFactory().create(),
                new FirelinkAwakeningFactory().create(),
                new CathedralOfTheDeepFactory().create(),
                new AnorLondoFactory().create(),
                new GreatSwampFactory().create(),
                new FarronKeepFactory().create(),
                new LothricCastleFactory().create(),
                new ThroneOfLothricFactory().create(),
                new FirelinkReturnFactory().create(),
                new KilnFactory(dice).create()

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