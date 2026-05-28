package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CombatTest {

    @Test
    void hit_thatDropsMonsterToZero_killsIt_andSkipsRetaliation() {
        Combat combat = new Combat(new ScriptedDice(true, 0));
        Player player = new Player("Wylder", 30, 5);
        Monster rat = new Monster("Rat", 5, 4);
        combat.resolveRound(player, rat, new Weapon("Sword", "Pitted.", 6), new RecordingOutput());

        assertFalse(rat.isAlive());
        assertEquals(30, player.getHp());
    }

    @Test
    void hit_thatLeavesMonsterAlive_drawsRetaliation() {
        Combat combat = new Combat(new ScriptedDice(true, 0));
        Player player = new Player("Wylder", 30, 5);
        Monster ogre = new Monster("Ogre", 20, 4);
        combat.resolveRound(player, ogre, new Weapon("Sword", "Pitted.", 6), new RecordingOutput());

        assertEquals(14, ogre.getHp());
        assertEquals(26, player.getHp());
    }

    @Test
    void miss_doesNoDamage_andNoRetaliation() {
        Combat combat = new Combat(new ScriptedDice(false, 0));
        Player player = new Player("Wylder", 30, 5);
        Monster ogre = new Monster("Ogre", 20, 4);
        combat.resolveRound(player, ogre, new Weapon("Sword", "Pitted.", 6), new RecordingOutput());

        assertEquals(20, ogre.getHp());
        assertEquals(30, player.getHp());
    }

    @Test
    void killing_aMonster_grantsOneAttackPower() {
        Combat combat = new Combat(new ScriptedDice(true, 0));
        Player player = new Player("Wylder", 30, 5);
        Monster rat = new Monster("Rat", 5, 4);
        combat.resolveRound(player, rat, new Weapon("Sword", "Pitted.", 6), new RecordingOutput());

        assertFalse(rat.isAlive());
        assertEquals(6, player.getAttackPower());
    }

    @Test
    void hitting_butNotKilling_doesNotGrantAttackPower() {
        Combat combat = new Combat(new ScriptedDice(true, 0));
        Player player = new Player("Wylder", 30, 5);
        Monster ogre = new Monster("Ogre", 20, 4);
        combat.resolveRound(player, ogre, new Weapon("Sword", "Pitted.", 6), new RecordingOutput());

        assertTrue(ogre.isAlive());
        assertEquals(5, player.getAttackPower());
    }

    @Test
    void missing_doesNotGrantAttackPower() {
        Combat combat = new Combat(new ScriptedDice(false, 0));
        Player player = new Player("Wylder", 30, 5);
        Monster ogre = new Monster("Ogre", 20, 4);
        combat.resolveRound(player, ogre, new Weapon("Sword", "Pitted.", 6), new RecordingOutput());

        assertEquals(5, player.getAttackPower());
    }

    @Test
    void multiHitWeapon_landsEveryHitWhenAllRollsSucceed() {
        Combat combat = new Combat(new ScriptedDice(true, 0));
        Player player = new Player("Wylder", 30, 5);
        Monster ogre = new Monster("Ogre", 40, 4);
        combat.resolveRound(player, ogre, new Weapon("Twinblades", "Paired.", 5, 0.8, 2), new RecordingOutput());

        assertEquals(30, ogre.getHp());
    }

    @Test
    void multiHitWeapon_stopsSwingingOnceMonsterIsDead() {
        RecordingOutput out = new RecordingOutput();
        Combat combat = new Combat(new ScriptedDice(true, 0));
        Player player = new Player("Wylder", 30, 5);
        Monster imp = new Monster("Imp", 4, 9);   // first 5-damage hit kills it

        combat.resolveRound(player, imp, new Weapon("Twinblades", "Paired.", 5, 0.8, 2), out);

        long hitLines = out.lines().stream().filter(l -> l.contains("hits the Imp")).count();
        assertEquals(1, hitLines);
        assertFalse(imp.isAlive());
    }

    @Test
    void killing_aMonsterWithADrop_awardsItToThePlayer() {
        Combat combat = new Combat(new ScriptedDice(true, 0));
        Player player = new Player("Wylder", 30, 5);
        Monster boss = new Monster("Aldrich", 4, 0, new BasicStrike(0.0), new Item("Cinders of Aldrich", "Ash."));

        combat.resolveRound(player, boss, new Weapon("Sword", "Pitted.", 6), new RecordingOutput());

        assertTrue(player.findItem("cinders of aldrich").isPresent());
    }

    @Test
    void killing_aMonsterWithoutADrop_awardsNothing() {
        Combat combat = new Combat(new ScriptedDice(true, 0));
        Player player = new Player("Wylder", 30, 5);
        Monster rat = new Monster("Rat", 4, 0);

        combat.resolveRound(player, rat, new Weapon("Sword", "Pitted.", 6), new RecordingOutput());

        assertTrue(player.getInventory().isEmpty());
    }
}
