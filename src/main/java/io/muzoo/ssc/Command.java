package io.muzoo.ssc;

public interface Command {
    String name();
    String description();
    void execute(GameContext context, String args);
}
