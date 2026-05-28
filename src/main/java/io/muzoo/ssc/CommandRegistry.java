package io.muzoo.ssc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CommandRegistry {
    private final Map<String, Command> byVerb = new LinkedHashMap<>();
    private final List<Command> commands = new ArrayList<>();

    public void register(Command command){
        commands.add(command);
        byVerb.put(command.name(), command);
        for (String alias : command.aliases()){
            byVerb.put(alias, command);
        }
    }

    public Command lookup(String verb){
        return byVerb.get(verb);
    }

    public Collection<Command> all(){
        return List.copyOf(commands);
    }
}
