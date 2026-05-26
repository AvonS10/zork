package io.muzoo.ssc;

import java.util.Scanner;
import java.util.Optional;

public class Game {
    private final Scanner scanner = new Scanner(System.in);
    private final Parser parser = new Parser();
    private final GameOutput out;
    private final Player player;
    private Room currentRoom;
    private boolean running = true;

    public Game(GameOutput out, Player player, Room startRoom){
        this.out = out;
        this.player = player;
        this.currentRoom = startRoom;
    }

    public void run(){
        out.println("Welcome! Type 'help' for available commands, 'quit' to exit.");
        look();

        while (running && scanner.hasNextLine()){
            String line = scanner.nextLine();
            if (line.isBlank()){
                continue;
            }
            handle(parser.parse(line));
        }
    }

    void handle(ParsedInput input){
        switch (input.verb()){
            case "info" -> showInfo();
            case "look" -> look();
            case "go" -> go(input.args());
            case "help" -> printHelp();
            case "quit" -> {
                out.println("Goodbye!");
                running = false;
            }
            default -> out.println(
                    "Command not recognized: \"" + input.verb() + "\". Type 'help' for available commands."
            );
        }
    }

    private void printHelp(){
        out.println("Available commands:");
        out.println("   info   - show your stats and where you are");
        out.println("   look   - describe your current surroundings");
        out.println("   go     - move north/east/south/west (e.g. 'go north')");
        out.println("   help   - list available commands");
        out.println("   quit   - exit the game");
    }

    private void showInfo(){
        out.println(player.getName() + "   HP " + player.getHp() + "/" + player.getHpMax() + "   ATK " + player.getAttackPower());
        out.println(currentRoom.getName() + " - " + currentRoom.getDescription());
    }

    private void look(){
        out.println(currentRoom.getName());
        out.println(currentRoom.getDescription());

    }

    private void go(String args){
        Optional<Direction> parsed = Direction.from(args);
        if (parsed.isEmpty()){
            out.println("Go where? Try: go north / east / south / west.");
            return;
        }

        Direction dir = parsed.get();
        Room next = currentRoom.getExit(dir);
        if (next == null){
            out.println("You can't go " + dir.name().toLowerCase() + " from here.");
            return;
        }
        currentRoom = next;
        look();
    }

}
