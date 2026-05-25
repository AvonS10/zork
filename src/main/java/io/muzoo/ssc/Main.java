package io.muzoo.ssc;
import io.muzoo.ssc.assignment.tracker.SscAssignment;
import java.util.Scanner;

public class Main extends SscAssignment {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome! Type 'help' for commands, 'quit' to exit.");

        while (scanner.hasNextLine()){
            String line = scanner.nextLine().trim();
            if (line.isEmpty()){
                continue;
            }

            String verb = line.toLowerCase();

            switch (verb){
                case "help" -> {
                    System.out.println("Available commands:");
                    System.out.println("   help   - list available commands");
                    System.out.println("   quit   - exit the game");
                }
                case "quit" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println(
                        "Command not recognized: \"" + line + "\". Type 'help' for available commands.");
            }
        }
    }
}