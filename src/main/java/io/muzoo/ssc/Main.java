package io.muzoo.ssc;
import io.muzoo.ssc.assignment.tracker.SscAssignment;
import java.util.Scanner;

public class Main extends SscAssignment {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome! Type 'quit' to exit.");

        while (scanner.hasNextLine()){
            String line = scanner.nextLine().trim();
            if (line.isEmpty()){
                continue;
            }
            if (line.equalsIgnoreCase("quit")){
                System.out.println("Goodbye!");
                break;
            }
            System.out.println("You typed: " + line);
        }
    }
}