package io.muzoo.ssc;
import io.muzoo.ssc.assignment.tracker.SscAssignment;

public class Main extends SscAssignment {

    public static void main(String[] args) {
        GameOutput out = new ConsoleOutput();

        Player player = new Player("Wylder", 30, 5);
        Room startRoom = new Room("Damp Cell", "A cramped old jail cell. Water drips somewhere in the dark. To the north, a heavy door blocks the way.");

        new Game(out, player, startRoom).run();
    }
}