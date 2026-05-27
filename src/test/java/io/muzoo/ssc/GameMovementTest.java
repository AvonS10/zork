package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.Parsed;

import static org.junit.jupiter.api.Assertions.*;

public class GameMovementTest {

    private Game twoRoomGame(RecordingOutput out){
        Room cell = new Room("Cell", "A damp cell.");
        Room hall = new Room("Hall", "A long hall.");
        cell.connect(Direction.NORTH, hall);
        CommandRegistry registry = new CommandRegistry();
        registry.register(new GoCommand());
        registry.register(new LookCommand());
        return new Game(out, new Player("Wylder", 30, 5), cell, registry);
    }

    @Test
    void go_throughADoor_describesTheNewRoom(){
        RecordingOutput out = new RecordingOutput();
        Game game = twoRoomGame(out);

        game.handle(new ParsedInput("go", "north"));

        assertTrue(out.lines().contains("Hall"));
        assertTrue(out.lines().contains("A long hall."));
    }

    @Test
    void go_intoAWall_doesNotMove(){
        RecordingOutput out = new RecordingOutput();
        Game game = twoRoomGame(out);

        game.handle(new ParsedInput("go", "south"));
        out.lines().clear();
        game.handle(new ParsedInput("look", ""));

        assertEquals("Cell", out.lines().get(0));
    }
}
