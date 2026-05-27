package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MonsterTest {
    @Test
    void takeDamage_clampsAtZero_andMarksDead(){
        Monster rat = new Monster("Rat", 5, 2);
        rat.takeDamage(99);
        assertEquals(0, rat.getHp());
        assertFalse(rat.isAlive());
    }
}
