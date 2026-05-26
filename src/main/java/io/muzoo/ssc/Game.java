package io.muzoo.ssc;

import java.util.Scanner;

public class Game {
    private final Scanner scanner = new Scanner(System.in);
    private final Parser parser = new Parser();
    private final GameOutput out;
    private boolean running = true;

    public Game(GameOutput out){
        this.out = out;
    }

    public void run(){
        out.println("Welcome! Type 'help' for available commands, 'quit' to exit.");

        while (running && scanner.hasNextLine()){
            String line = scanner.nextLine();
            if (line.isBlank()){
                continue;
            }
            handle(parser.parse(line));
        }
    }

    private void handle(ParsedInput input){
        switch (input.verb()){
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
        out.println("   help   - list available commands");
        out.println("   quit   - exit the game");
    }

}
