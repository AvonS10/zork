package io.muzoo.ssc;
import io.muzoo.ssc.assignment.tracker.SscAssignment;

public class Main extends SscAssignment {

    public static void main(String[] args) {
        GameOutput out = new ConsoleOutput();
        DiceRoller dice = new RandomDiceRoller();
        Combat combat = new Combat(dice);
        RoomView view = new RoomView();

        Player player = new Player("Wylder", 30, 5);
        Room cell = new Room("Damp Cell", "A cramped old jail cell. Water drips somewhere in the dark. To the north, a heavy door blocks the way.");
        Room corridor = new Room("Stone Corridor", "A narrow corridor of damp mossy stone. The cell lies back to the south.");
        cell.connect(Direction.NORTH, corridor);

        cell.addItem(new Item("Rusty Key", "A corroded iron key. It might still turn a lock."));
        corridor.addItem(new Weapon("Broken Sword", "A short sword with a broken blade. Better than fits.", 6));
        corridor.addMonster(new Monster("Ghoul", 12, 3));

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

        new Game(out, player, cell, registry).run();
    }
}