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

    @Test
    void lookup_resolvesAliasesToTheSameCommand(){
        CommandRegistry registry = new CommandRegistry();
        LookCommand look = new LookCommand(view);
        registry.register(look);

        assertSame(look, registry.lookup("look"));
        assertSame(look, registry.lookup("l"));
    }

    @Test
    void all_listsEachCommandOnce_despiteAliases(){
        CommandRegistry registry = new CommandRegistry();
        registry.register(new InventoryCommand());

        List<String> verbs = registry.all().stream().map(Command::name).collect(Collectors.toList());
        assertEquals(List.of("inventory"), verbs);
    }
}
