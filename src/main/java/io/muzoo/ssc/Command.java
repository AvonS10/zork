package io.muzoo.ssc;

import java.util.List;

public interface Command {
    String name();
    String description();
    void execute(GameContext context, String args);

    default List<String> aliases(){
        return List.of();
    }
}
