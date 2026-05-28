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

    @Test
    void takeDamage_returnsActualHpLost_clampedAtZero() {
        Monster rat = new Monster("Rat", 5, 2);
        assertEquals(5, rat.takeDamage(99));
        assertEquals(0, rat.takeDamage(3));
    }

    @Test
    void heal_clampsAtHpMax() {
        Monster ogre = new Monster("Ogre", 20, 4);
        ogre.takeDamage(15);
        ogre.heal(99);
        assertEquals(20, ogre.getHp());
    }

    @Test
    void restoreFull_setsHpToMax() {
        Monster ogre = new Monster("Ogre", 20, 4);
        ogre.takeDamage(15);
        ogre.restoreFull();
        assertEquals(20, ogre.getHp());
    }
}
