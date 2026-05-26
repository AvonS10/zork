package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ParserTest {

    private final Parser parser = new Parser();

    @Test
    void verbOnly_hasEmptArgs() {
        ParsedInput input = parser.parse("help");
        assertEquals("help", input.verb());
        assertEquals("", input.args());
    }

    @Test
    void verbIsLowercased(){
        assertEquals("quit", parser.parse("QUIT").verb());

    }

    @Test
    void multiWordArgsArePreserved(){
        ParsedInput input = parser.parse("take rusty sword");
        assertEquals("take", input.verb());
        assertEquals("rusty sword", input.args());
    }

    @Test
    void extraWhitespaceIsCollapsedAroundVerb(){
        ParsedInput input = parser.parse("   attack  troll with sword   ");
        assertEquals("attack", input.verb());
        assertEquals("troll with sword", input.args());
    }
}


