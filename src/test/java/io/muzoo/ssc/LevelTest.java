package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class LevelTest {

    @Test
    void level_exposesItsConfiguredData() {
        Room start = new Room("Start", "Begin.");
        Objective obj = new DefeatAllObjective();
        Level level = new Level("Dungeon One", "You wake...", start, List.of(start), obj);

        assertEquals("Dungeon One", level.getName());
        assertEquals("You wake...", level.getIntro());
        assertSame(start, level.getStartRoom());
        assertSame(obj, level.getObjective());
        assertEquals(List.of(start), level.getRooms());
    }
}
