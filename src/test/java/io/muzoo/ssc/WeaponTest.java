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
}
