package io.muzoo.ssc;

import java.util.Scanner;

public class Game {
    private final Scanner scanner = new Scanner(System.in);
    private boolean running = true;

    public void run(){
        System.out.println("Welcome! Type 'help' for available commands, 'quit' to exit.");

        while (running && scanner.hasNextLine()){
            String line = scanner.nextLine().trim();
            if (line.isEmpty()){
                continue;
            }
            handle(line);
        }
    }

    private void handle(String line){
        switch (line.toLowerCase()){
            case "help" -> printHelp();
            case "quit" -> {
                System.out.println("Goodbye!");
                running = false;
            }
            default -> System.out.println(
                    "Command not recognized: \"" + line + "\". Type 'help' for available commands."
            );
        }
    }

    private void printHelp(){
        System.out.println("Available commands:");
        System.out.println("   help   - list available commands");
        System.out.println("   quit   - exit the game");
    }

}
