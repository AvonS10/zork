package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ObjectiveTest {

    @Test
    void defeatAll_incomplete_whileAnyMonsterLives() {
        Room a = new Room("Cave", "Dark.");
        Room b = new Room("Lair", "Damp.");
        b.addMonster(new Monster("Goblin", 5, 2));
        Level level = new Level("Test", "Begin.", a, List.of(a, b), new DefeatAllObjective());

        assertFalse(level.isComplete(new Player("Wylder", 30, 5)));
    }

    @Test
    void defeatAll_complete_whenAllMonstersDead() {
        Room a = new Room("Cave", "Dark.");
        Room b = new Room("Lair", "Damp.");
        Monster goblin = new Monster("Goblin", 5, 2);
        b.addMonster(goblin);
        goblin.takeDamage(99);
        Level level = new Level("Test", "Begin.", a, List.of(a, b), new DefeatAllObjective());

        assertTrue(level.isComplete(new Player("Wylder", 30, 5)));
    }

    @Test
    void fetchItem_complete_whenItemIsInTargetRoom() {
        Room start = new Room("Start", "Begin.");
        Room shrine = new Room("Shrine", "Holy.");
        shrine.addItem(new Item("Amulet", "Glowing."));
        Level level = new Level("Test", "Begin.", start, List.of(start, shrine),
                new FetchItemObjective("Amulet", "Shrine"));

        assertTrue(level.isComplete(new Player("Wylder", 30, 5)));
    }

    @Test
    void fetchItem_incomplete_whenItemIsElsewhere() {
        Room start = new Room("Start", "Begin.");
        start.addItem(new Item("Amulet", "Glowing."));
        Room shrine = new Room("Shrine", "Holy.");
        Level level = new Level("Test", "Begin.", start, List.of(start, shrine),
                new FetchItemObjective("Amulet", "Shrine"));

        assertFalse(level.isComplete(new Player("Wylder", 30, 5)));
    }

    @Test
    void fetchItem_incomplete_whenPlayerStillCarriesIt() {
        Room start = new Room("Start", "Begin.");
        Room shrine = new Room("Shrine", "Holy.");
        Player player = new Player("Wylder", 30, 5);
        player.addItem(new Item("Amulet", "Glowing."));
        Level level = new Level("Test", "Begin.", start, List.of(start, shrine),
                new FetchItemObjective("Amulet", "Shrine"));

        assertFalse(level.isComplete(player));
    }

    @Test
    void defeatBoss_incomplete_whileBossIsAlive() {
        Room start = new Room("Start", "Begin.");
        Room throne = new Room("Throne", "Gold.");
        throne.addMonster(new Monster("Dragon", 50, 10));
        Level level = new Level("Test", "Begin.", start, List.of(start, throne),
                new DefeatBossObjective("Dragon"));

        assertFalse(level.isComplete(new Player("Wylder", 30, 5)));
    }

    @Test
    void defeatBoss_complete_whenBossIsDead_evenIfOtherMonstersLive() {
        Room start = new Room("Start", "Begin.");
        Room throne = new Room("Throne", "Gold.");
        Monster dragon = new Monster("Dragon", 50, 10);
        dragon.takeDamage(99);
        throne.addMonster(dragon);
        throne.addMonster(new Monster("Imp", 5, 1));
        Level level = new Level("Test", "Begin.", start, List.of(start, throne),
                new DefeatBossObjective("Dragon"));

        assertTrue(level.isComplete(new Player("Wylder", 30, 5)));
    }

}
