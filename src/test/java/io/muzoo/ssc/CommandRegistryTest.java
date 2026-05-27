package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.stream.Collectors;
import static org.junit.jupiter.api.Assertions.*;


public class CommandRegistryTest {

    @Test
    void lookup_findsRegisteredVerb_andMissesUnknown(){
        CommandRegistry registry = new CommandRegistry();
        registry.register(new LookCommand());

        assertNotNull(registry.lookup("look"));
        assertNull(registry.lookup("kaboom"));
    }

    @Test
    void all_preservesRegistrationOrder(){
        CommandRegistry registry = new CommandRegistry();
        registry.register(new InfoCommand());
        registry.register(new LookCommand());
        registry.register(new GoCommand());

        List<String> verbs = registry.all().stream().map(Command::name).collect(Collectors.toList());
        assertEquals(List.of("info", "look", "go"), verbs);
    }
}
