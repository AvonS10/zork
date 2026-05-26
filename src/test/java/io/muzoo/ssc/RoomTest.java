package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RoomTest {

    @Test
    void connect_createsASymmetricDoor(){
        Room a = new Room("A", "Room A.");
        Room b = new Room("B", "Room B.");

        a.connect(Direction.NORTH, b);

        assertSame(b, a.getExit(Direction.NORTH));
        assertSame(a, b.getExit(Direction.SOUTH));
    }

    @Test
    void getExit_returnsNullWhenNoDoor(){
        assertNull(new Room("A", "Room A.").getExit(Direction.EAST));
    }
}
