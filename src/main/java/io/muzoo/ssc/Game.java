package io.muzoo.ssc;

import java.util.List;
import java.util.Scanner;

public class Game implements GameContext{
    private final Scanner scanner = new Scanner(System.in);
    private final Parser parser = new Parser();
    private final GameOutput out;
    private final CommandRegistry registry;
    private final Player player;
    private final List<Level> levels;
    private int currentLevelIndex = 0;
    private Room currentRoom;
    private boolean running = true;

    public Game(GameOutput out, Player player, List<Level> levels, CommandRegistry registry){
        this.out = out;
        this.player = player;
        this.levels = List.copyOf(levels);
        this.registry = registry;
        this.currentRoom = this.levels.get(0).getStartRoom();
    }

    Game(GameOutput out, Player player, Room startRoom, CommandRegistry registry){
        this(out, player, List.of(new Level(startRoom.getName(), "", startRoom, List.of(startRoom), new DefeatAllObjective())), registry);
    }

    public void run(){
        out.println("Welcome! Type 'help' for available commands, 'quit' to exit.");
        enterLevel(currentLevel());

        while (running && scanner.hasNextLine()){
            String line = scanner.nextLine();
            if (line.isBlank()){
                continue;
            }
            handle(parser.parse(line));
            advanceIfComplete();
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

    void advanceIfComplete(){
        Level level = currentLevel();
        if (!level.isComplete(player, currentRoom)){
            return;
        }

        out.println("");
        if (!level.getOutro().isBlank()){
            out.println(level.getOutro());
        } else {
            out.println("--- " + level.getName() + " complete! ---");
        }

        if (currentLevelIndex == levels.size() - 1){
            if (level.getOutro().isBlank()){
                out.println("");
                out.println("You stand victorious. All trials are overcome.");
            }
            stop();
            return;
        }

        player.restoreFull();
        out.println("You rest a while and recover your strength. (HP " + player.getHp() + "/" + player.getHpMax() + ")");
        currentLevelIndex++;
        enterLevel(currentLevel());
    }

    private void enterLevel(Level level){
        currentRoom = level.getStartRoom();
        out.println("");
        out.println("--- " + level.getName() + " ---");
        out.println(level.getIntro());
        handle(new ParsedInput("look", ""));
    }

    private Level currentLevel(){
        return levels.get(currentLevelIndex);
    }

    @Override public GameOutput out() {return out;}
    @Override public Player player() {return player; }
    @Override public Room currentRoom() {return currentRoom;}
    @Override public Objective currentObjective() {return currentLevel().getObjective();}
    @Override public void moveTo(Room room) {this.currentRoom = room;}
    @Override public void stop() {this.running = false;}
}