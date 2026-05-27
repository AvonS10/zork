package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.stream.Collectors;
import static org.junit.jupiter.api.Assertions.*;


public class CommandRegistryTest {

    RoomView view = new RoomView();

    @Test
    void lookup_findsRegisteredVerb_andMissesUnknown(){
        CommandRegistry registry = new CommandRegistry();
        registry.register(new LookCommand(view));

        assertNotNull(registry.lookup("look"));
        assertNull(registry.lookup("kaboom"));
    }

    @Test
    void all_preservesRegistrationOrder(){
        CommandRegistry registry = new CommandRegistry();
        registry.register(new InfoCommand());
        registry.register(new LookCommand(view));
        registry.register(new GoCommand(view));

        List<String> verbs = registry.all().stream().map(Command::name).collect(Collectors.toList());
        assertEquals(List.of("info", "look", "go"), verbs);
    }
}
