package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


public class GameInfoLookTest {

    @Test
    void look_printsRoomNameThenDescription() {
        RecordingOutput out = new RecordingOutput();
        Game game = new Game(out, new Player("Wylder", 30, 5), new Room("Cell", "A damp cell."));

        game.handle(new ParsedInput("look", ""));

        assertEquals(List.of("Cell", "A damp cell."), out.lines());
    }

    @Test
    void info_reflectsPlayerStats() {
        RecordingOutput out = new RecordingOutput();
        Game game = new Game(out, new Player("Wylder", 30, 5), new Room("Cell", "A damp cell."));

        game.handle(new ParsedInput("info", ""));

        String statLine = out.lines().get(0);
        assertTrue(statLine.contains("Wylder"));
        assertTrue(statLine.contains("30"));
        assertTrue(statLine.contains("5"));
    }
}
