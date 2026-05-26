package io.muzoo.ssc;

import java.util.Scanner;

public class Game {
    private final Scanner scanner = new Scanner(System.in);
    private final Parser parser = new Parser();
    private boolean running = true;

    public void run(){
        System.out.println("Welcome! Type 'help' for available commands, 'quit' to exit.");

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
                System.out.println("Goodbye!");
                running = false;
            }
            default -> System.out.println(
                    "Command not recognized: \"" + input.verb() + "\". Type 'help' for available commands."
            );
        }
    }

    private void printHelp(){
        System.out.println("Available commands:");
        System.out.println("   help   - list available commands");
        System.out.println("   quit   - exit the game");
    }

}
