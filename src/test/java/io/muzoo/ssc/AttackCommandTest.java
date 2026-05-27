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
}
