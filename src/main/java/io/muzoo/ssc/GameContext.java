package io.muzoo.ssc;

public interface GameContext {
    GameOutput out();
    Player player();
    Room currentRoom();
    Objective currentObjective();
    void moveTo(Room room);
    void stop();
}
