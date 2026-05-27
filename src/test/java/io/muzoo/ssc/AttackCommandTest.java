package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AttackCommandTest {
    private Game gameWith(RecordingOutput out, Room room, Player player) {
        CommandRegistry registry = new CommandRegistry();
        registry.register(new AttackCommand(new Combat(new ScriptedDice(false, 0))));
        return new Game(out, player, room, registry);
    }

    @Test
    void attackingWithANonWeapon_isRejected_andNonMutating() {
        RecordingOutput out = new RecordingOutput();
        Room room = new Room("Cell", "Damp.");
        Monster goblin = new Monster("Goblin", 12, 3);
        room.addMonster(goblin);
        Player player = new Player("Wylder", 30, 5);
        player.addItem(new Item("Rusty Key", "Not a weapon."));
        Game game = gameWith(out, room, player);

        game.handle(new ParsedInput("attack", "goblin with rusty key"));

        assertEquals(12, goblin.getHp());
        assertTrue(out.lines().get(0).toLowerCase().contains("weapon"));
    }

    @Test
    void attackWith_oneMonsterPresent_needsNoMonsterName() {
        RecordingOutput out = new RecordingOutput();
        Room room = new Room("Cell", "Damp.");
        room.addMonster(new Monster("Goblin", 5, 3));
        Player player = new Player("Wylder", 30, 5);
        player.addItem(new Weapon("Rusty Sword", "Pitted.", 6));
        Game game = gameWith(out, room, player);

        game.handle(new ParsedInput("attack", "with rusty sword"));

        String joined = String.join("\n", out.lines()).toLowerCase();
        assertTrue(joined.contains("goblin"));
        assertFalse(joined.contains("nothing here"));
    }

    @Test
    void fatalRetaliation_endsTheGame_withADeathScreen() {
        RecordingOutput out = new RecordingOutput();
        Room room = new Room("Cell", "Damp.");
        Monster ogre = new Monster("Ogre", 100, 5);
        room.addMonster(ogre);
        Player player = new Player("Wylder", 5, 5);
        player.addItem(new Weapon("Sword", "Sharp.", 6));
        CommandRegistry registry = new CommandRegistry();
        registry.register(new AttackCommand(new Combat(new ScriptedDice(true, 0))));
        Game game = new Game(out, player, room, registry);

        game.handle(new ParsedInput("attack", "ogre with sword"));

        assertFalse(player.isAlive());
        assertFalse(game.isRunning());
        String joined = String.join("\n", out.lines()).toLowerCase();
        assertTrue(joined.contains("collapse") || joined.contains("ends"));
    }

    @Test
    void nonFatalRetaliation_doesNotEndTheGame() {
        RecordingOutput out = new RecordingOutput();
        Room room = new Room("Cell", "Damp.");
        Monster ogre = new Monster("Ogre", 100, 3);
        room.addMonster(ogre);
        Player player = new Player("Wylder", 30, 5);
        player.addItem(new Weapon("Sword", "Sharp.", 6));
        CommandRegistry registry = new CommandRegistry();
        registry.register(new AttackCommand(new Combat(new ScriptedDice(true, 0))));
        Game game = new Game(out, player, room, registry);

        game.handle(new ParsedInput("attack", "ogre with sword"));

        assertTrue(player.isAlive());
        assertTrue(game.isRunning());
    }
}
