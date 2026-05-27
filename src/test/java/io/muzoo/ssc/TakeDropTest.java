package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TakeDropTest {

    private Game gameWith(RecordingOutput out, Room room, Player player){
        CommandRegistry registry = new CommandRegistry();
        registry.register(new TakeCommand());
        registry.register(new DropCommand());
        return new Game(out, player, room, registry);
    }

    @Test
    void take_movesItemFromRoomToInventory(){
        RecordingOutput out = new RecordingOutput();
        Room room = new Room("Cell", "A damp cell.");
        room.addItem(new Weapon("Rusty Sword", "A pitted blade.", 6));
        Player player = new Player("Wylder", 30, 5);
        Game game = gameWith(out, room, player);

        game.handle(new ParsedInput("take", "rusty sword"));

        assertTrue(room.findItem("rusty sword").isEmpty());
        assertTrue(player.findItem("rusty sword").isPresent());
    }

    @Test
    void take_missingItem_isFriendly_andNonMutating() {
        RecordingOutput out = new RecordingOutput();
        Room room = new Room("Cell", "A damp cell.");
        Player player = new Player("Wylder", 30, 5);
        Game game = gameWith(out, room, player);

        game.handle(new ParsedInput("take", "lantern"));

        assertTrue(player.findItem("lantern").isEmpty());
        assertTrue(out.lines().get(0).toLowerCase().contains("no"));
    }

    @Test
    void drop_movesItemFromInventoryToRoom() {
        RecordingOutput out = new RecordingOutput();
        Room room = new Room("Cell", "A damp cell.");
        Player player = new Player("Wylder", 30, 5);
        player.addItem(new Item("Brass Key", "Small and tarnished."));
        Game game = gameWith(out, room, player);

        game.handle(new ParsedInput("drop", "brass key"));

        assertTrue(player.findItem("brass key").isEmpty());
        assertTrue(room.findItem("brass key").isPresent());
    }
}
