package io.muzoo.ssc;

public interface Objective {
    String describe();
    boolean isComplete(Level level, Player player, Room current);
}
