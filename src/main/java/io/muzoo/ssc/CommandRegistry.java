package io.muzoo.ssc;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class CommandRegistry {
    private final Map<String, Command> byVerb = new LinkedHashMap<>();

    public void register(Command command){
        byVerb.put(command.name(), command);
    }

    public Command lookup(String verb){
        return byVerb.get(verb);
    }

    public Collection<Command> all(){
        return byVerb.values();
    }
}
