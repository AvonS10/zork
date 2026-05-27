package io.muzoo.ssc;

public interface GameContext {
    GameOutput out();
    Player player();
    Room currentRoom();
    void moveTo(Room room);
    void stop();
}
