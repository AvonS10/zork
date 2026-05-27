package io.muzoo.ssc;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

public class GameMovementTest {

    RoomView view = new RoomView();

    private Game twoRoomGame(RecordingOutput out){
        Room cell = new Room("Cell", "A damp cell.");
        Room hall = new Room("Hall", "A long hall.");
        cell.connect(Direction.NORTH, hall);
        CommandRegistry registry = new CommandRegistry();
        registry.register(new GoCommand(view));
        registry.register(new LookCommand(view));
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

    @Test
    void arrival_rendersTheFullRoom_likeLook() {
        RecordingOutput out = new RecordingOutput();
        Room cell = new Room("Cell", "A damp cell.");
        Room hall = new Room("Hall", "A long hall.");
        hall.addMonster(new Monster("Goblin", 5, 2));
        cell.connect(Direction.NORTH, hall);
        RoomView view = new RoomView();
        CommandRegistry registry = new CommandRegistry();
        registry.register(new GoCommand(view));
        Game game = new Game(out, new Player("Wylder", 30, 5), cell, registry);

        game.handle(new ParsedInput("go", "north"));

        assertTrue(String.join("\n", out.lines()).contains("Goblin"));
    }

    @Test
    void successfulMove_healsTwoHp() {
        RecordingOutput out = new RecordingOutput();
        Room cell = new Room("Cell", "A damp cell.");
        Room hall = new Room("Hall", "A long hall.");
        cell.connect(Direction.NORTH, hall);
        CommandRegistry registry = new CommandRegistry();
        registry.register(new GoCommand(view));
        Player wounded = new Player("Wylder", 30, 5);
        wounded.takeDamage(10);
        Game game = new Game(out, wounded, cell, registry);

        game.handle(new ParsedInput("go", "north"));

        assertEquals(22, wounded.getHp());
    }

    @Test
    void successfulMove_clampsHealAtHpMax() {
        RecordingOutput out = new RecordingOutput();
        Room cell = new Room("Cell", "A damp cell.");
        Room hall = new Room("Hall", "A long hall.");
        cell.connect(Direction.NORTH, hall);
        CommandRegistry registry = new CommandRegistry();
        registry.register(new GoCommand(view));
        Player full = new Player("Wylder", 30, 5);
        Game game = new Game(out, full, cell, registry);

        game.handle(new ParsedInput("go", "north"));

        assertEquals(30, full.getHp());
    }

    @Test
    void failedMove_doesNotHeal() {
        RecordingOutput out = new RecordingOutput();
        Room cell = new Room("Cell", "A damp cell.");
        CommandRegistry registry = new CommandRegistry();
        registry.register(new GoCommand(view));
        Player wounded = new Player("Wylder", 30, 5);
        wounded.takeDamage(10);
        Game game = new Game(out, wounded, cell, registry);

        game.handle(new ParsedInput("go", "north"));

        assertEquals(20, wounded.getHp());
    }
}
