package io.muzoo.ssc;

import java.util.Scanner;

public class Game implements GameContext{
    private final Scanner scanner = new Scanner(System.in);
    private final Parser parser = new Parser();
    private final GameOutput out;
    private final CommandRegistry registry;
    private final Player player;
    private Room currentRoom;
    private boolean running = true;

    public Game(GameOutput out, Player player, Room startRoom, CommandRegistry registry){
        this.out = out;
        this.player = player;
        this.currentRoom = startRoom;
        this.registry = registry;
    }

    public void run(){
        out.println("Welcome! Type 'help' for available commands, 'quit' to exit.");
        handle(new ParsedInput("look", ""));

        while (running && scanner.hasNextLine()){
            String line = scanner.nextLine();
            if (line.isBlank()){
                continue;
            }
            handle(parser.parse(line));
        }
    }

    void handle(ParsedInput input){
        Command command = registry.lookup(input.verb());
        if (command == null){
            out.println("Command not recognized: \"" + input.verb() + "\". Type 'help' for available commands.");
            return;
        }
        command.execute(this, input.args());
    }

    boolean isRunning() {return running;}

    @Override public GameOutput out() {return out;}
    @Override public Player player() {return player; }
    @Override public Room currentRoom() {return currentRoom;}
    @Override public void moveTo(Room room) {this.currentRoom = room;}
    @Override public void stop() {this.running = false;}


}
