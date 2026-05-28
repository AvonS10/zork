package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


public class GameInfoLookTest {


    private CommandRegistry registryWith(Command... commands){
        CommandRegistry r = new CommandRegistry();
        for (Command c : commands) r.register(c);
        return r;
    }

    @Test
    void look_printsRoomNameThenDescription() {
        RecordingOutput out = new RecordingOutput();
        Game game = new Game(out, new Player("Wylder", 30, 5), new Room("Cell", "A damp cell."), registryWith(new LookCommand(new RoomView())));

        game.handle(new ParsedInput("look", ""));

        assertEquals(List.of("Cell -- A damp cell."), out.lines());
    }

    @Test
    void info_reflectsPlayerStats() {
        RecordingOutput out = new RecordingOutput();
        Game game = new Game(out, new Player("Wylder", 30, 5), new Room("Cell", "A damp cell."), registryWith(new InfoCommand()));

        game.handle(new ParsedInput("info", ""));

        String statLine = out.lines().get(0);
        assertTrue(statLine.contains("Wylder"));
        assertTrue(statLine.contains("30"));
        assertTrue(statLine.contains("5"));
    }

    @Test
    void info_includesTheCurrentObjective() {
        RecordingOutput out = new RecordingOutput();
        Room room = new Room("Cell", "A damp cell.");
        Level level = new Level("Test", "Intro.", room, List.of(room),
                new FetchItemObjective("Brass Key", "The Vault"));
        Game game = new Game(out, new Player("Wylder", 30, 5),
                List.of(level), registryWith(new InfoCommand()));

        game.handle(new ParsedInput("info", ""));

        String joined = String.join("\n", out.lines());
        assertTrue(joined.contains("Brass Key"));
        assertTrue(joined.contains("The Vault"));
    }
}
