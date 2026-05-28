package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WeaponTest {

    @Test
    void weapon_isUsableWhereverAnItemIs(){
        Item item = new Weapon("Rusty Sword", "A pitted blade", 6);
        assertEquals("Rusty Sword", item.getName());
        assertTrue(item.matches("rusty sword"));
    }

    @Test
    void room_storesAWeaponAsAnItem_andFindsIt(){
        Room room = new Room("Armory", "Rocks of steel.");
        room.addItem(new Weapon("War Axe", "Heavy.", 15));

        assertTrue(room.findItem("WAR AXE").isPresent());
    }

    @Test
    void weapon_clampsHitChance_andFloorsHitsAtOne() {
        Weapon over = new Weapon("Overcharged", "Bad numbers.", 5, 1.5, 0);
        assertEquals(1.0, over.getHitChance());
        assertEquals(1, over.getHits());

        Weapon under = new Weapon("Cursed", "Bad numbers.", 5, -0.5, 3);
        assertEquals(0.0, under.getHitChance());
        assertEquals(3, under.getHits());
    }

    @Test
    void weapon_threeArgCtor_isReliableSingleHit() {
        Weapon w = new Weapon("Plain Sword", "Nothing special.", 6);
        assertEquals(1.0, w.getHitChance());
        assertEquals(1, w.getHits());
    }

}
