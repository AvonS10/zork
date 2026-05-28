package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


public class GameLevelTransitionTest {

    private Game twoLevelGame(RecordingOutput out, Player player, Level one, Level two) {
        CommandRegistry registry = new CommandRegistry();
        registry.register(new AttackCommand(new Combat(new ScriptedDice(true, 0))));
        registry.register(new LookCommand(new RoomView()));
        return new Game(out, player, List.of(one, two), registry);
    }

    private Level defeatAllLevel(String name, String intro, Room room) {
        return new Level(name, intro, room, List.of(room), new DefeatAllObjective());
    }

    @Test
    void completingALevel_bannersTransitionsRefillsAndIntrosTheNext() {
        RecordingOutput out = new RecordingOutput();
        Room cell = new Room("Cell", "Damp.");
        cell.addMonster(new Monster("Rat", 1, 1));
        Room hall = new Room("Hall", "Grand.");

        Player player = new Player("Wylder", 30, 5);
        player.takeDamage(20);
        player.addItem(new Weapon("Sword", "Sharp.", 6));

        Game game = twoLevelGame(out, player,
                defeatAllLevel("Level One", "Intro one.", cell),
                defeatAllLevel("Level Two", "Intro two.", hall));

        game.handle(new ParsedInput("attack", "rat with sword"));
        game.advanceIfComplete();

        String joined = String.join("\n", out.lines());
        assertTrue(joined.contains("Level One complete!"));
        assertTrue(joined.contains("Intro two."));
        assertTrue(joined.contains("Hall"));
        assertEquals(30, player.getHp());
    }

    @Test
    void playerCarriesInventoryAndAttackPower_acrossTransition() {
        RecordingOutput out = new RecordingOutput();
        Room cell = new Room("Cell", "Damp.");
        cell.addMonster(new Monster("Rat", 1, 1));
        Room hall = new Room("Hall", "Grand.");

        Player player = new Player("Wylder", 30, 5);
        player.addItem(new Weapon("Sword", "Sharp.", 6));

        Game game = twoLevelGame(out, player,
                defeatAllLevel("One", "I1.", cell),
                defeatAllLevel("Two", "I2.", hall));

        game.handle(new ParsedInput("attack", "rat with sword"));
        game.advanceIfComplete();

        assertTrue(player.findItem("sword").isPresent());
        assertEquals(6, player.getAttackPower());
    }

    @Test
    void completingTheFinalLevel_winsAndStopsTheGame() {
        RecordingOutput out = new RecordingOutput();
        Room arena = new Room("Arena", "Final.");
        arena.addMonster(new Monster("Boss", 1, 1));
        Player player = new Player("Wylder", 30, 5);
        player.addItem(new Weapon("Sword", "Sharp.", 6));

        CommandRegistry registry = new CommandRegistry();
        registry.register(new AttackCommand(new Combat(new ScriptedDice(true, 0))));
        Level only = new Level("Finale", "End.", arena, List.of(arena),
                new DefeatBossObjective("Boss"));
        Game game = new Game(out, player, List.of(only), registry);

        game.handle(new ParsedInput("attack", "boss with sword"));
        game.advanceIfComplete();

        assertFalse(game.isRunning());
        String joined = String.join("\n", out.lines()).toLowerCase();
        assertTrue(joined.contains("victorious") || joined.contains("trials overcome"));
    }

    @Test
    void incompleteLevel_doesNotTransition() {
        RecordingOutput out = new RecordingOutput();
        Room cell = new Room("Cell", "Damp.");
        cell.addMonster(new Monster("Ogre", 100, 3));
        Room hall = new Room("Hall", "Grand.");

        Player player = new Player("Wylder", 30, 5);
        player.addItem(new Weapon("Sword", "Sharp.", 6));
        Game game = twoLevelGame(out, player,
                defeatAllLevel("One", "I1.", cell),
                defeatAllLevel("Two", "I2.", hall));

        game.handle(new ParsedInput("attack", "ogre with sword"));
        game.advanceIfComplete();

        out.lines().clear();
        game.handle(new ParsedInput("look", ""));
        assertEquals("Cell -- Damp.", out.lines().get(0));
    }

    @Test
    void finalLevelWithOutro_printsTheOutroAsTheVictoryBanner() {
        RecordingOutput out = new RecordingOutput();
        Room arena = new Room("Kiln", "Fire.");
        arena.addMonster(new Monster("Soul of Cinder", 1, 1));
        Player player = new Player("Wylder", 30, 5);
        player.addItem(new Weapon("Sword", "Sharp.", 6));
        CommandRegistry registry = new CommandRegistry();
        registry.register(new AttackCommand(new Combat(new ScriptedDice(true, 0))));
        Level kiln = new Level("Kiln", "End.", arena, List.of(arena),
                new DefeatBossObjective("Soul of Cinder"),
                "THE FIRE IS LINKED. You have prevailed, Ashen One.");
        Game game = new Game(out, player, List.of(kiln), registry);

        game.handle(new ParsedInput("attack", "soul of cinder with sword"));
        game.advanceIfComplete();

        assertFalse(game.isRunning());
        assertTrue(String.join("\n", out.lines()).contains("THE FIRE IS LINKED"));
    }
}
