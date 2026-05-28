package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameDispatchTest {

    @Test
    void help_listsEveryRegisteredCommand_withoutHandMaintainedText(){
        RecordingOutput out = new RecordingOutput();
        CommandRegistry registry = new CommandRegistry();
        registry.register(new InfoCommand());
        registry.register(new HelpCommand(registry));
        Game game = new Game(out, new Player("Wylder", 30, 5), new Room("Cell", "A damp cell."), registry);

        game.handle(new ParsedInput("help", ""));

        String joined = String.join("\n", out.lines());
        assertTrue(joined.contains("info"));
        assertTrue(joined.contains("help"));
    }

    @Test
    void unknownVerb_isReported_andDoesNotThrow(){
        RecordingOutput out = new RecordingOutput();
        Game game = new Game(out, new Player("Wylder", 30, 5), new Room("Cell", "A damp cell."), new CommandRegistry());

        game.handle(new ParsedInput("xyzzy", ""));
        assertTrue(out.lines().get(0).toLowerCase().contains("not recognized"));

    }

    @Test
    void anAlias_dispatchesTheAliasedCommand(){
        RecordingOutput out = new RecordingOutput();
        CommandRegistry registry = new CommandRegistry();
        registry.register(new InventoryCommand());
        Game game = new Game(out, new Player("Wylder", 30, 5), new Room("Cell", "Damp."), registry);

        game.handle(new ParsedInput("i", ""));

        assertTrue(out.lines().get(0).toLowerCase().contains("carrying"));
    }
}
