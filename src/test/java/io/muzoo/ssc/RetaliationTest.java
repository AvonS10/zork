package io.muzoo.ssc;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RetaliationTest {

    @Test
    void basicStrike_onSuccessfulRoll_dealsAttackPowerToPlayer() {
        Player player = new Player("Wylder", 30, 5);
        Monster ghoul = new Monster("Ghoul", 12, 4);

        new BasicStrike(0.5).retaliate(player, ghoul, new ScriptedDice(true, 0), new RecordingOutput());

        assertEquals(26, player.getHp());
    }

    @Test
    void basicStrike_onFailedRoll_dealsNothing() {
        Player player = new Player("Wylder", 30, 5);
        Monster ghoul = new Monster("Ghoul", 12, 4);

        new BasicStrike(0.5).retaliate(player, ghoul, new ScriptedDice(false, 0), new RecordingOutput());

        assertEquals(30, player.getHp());
    }

    @Test
    void strike_onHit_dealsConfiguredDamage_andNarratesLabel() {
        Player player = new Player("Wylder", 30, 5);
        Monster knight = new Monster("Knight", 20, 0);
        RecordingOutput out = new RecordingOutput();

        new Strike(0.6, 9, "The knight runs you through", "The knight's thrust scrapes past")
                .retaliate(player, knight, new ScriptedDice(true, 0), out);

        assertEquals(21, player.getHp());
        assertTrue(out.lines().get(0).startsWith("The knight runs you through for 9"));
    }

    @Test
    void strike_onMiss_dealsNothing_andNarratesMiss() {
        Player player = new Player("Wylder", 30, 5);
        Monster knight = new Monster("Knight", 20, 0);
        RecordingOutput out = new RecordingOutput();

        new Strike(0.6, 9, "Hit text", "The knight's thrust scrapes past")
                .retaliate(player, knight, new ScriptedDice(false, 0), out);

        assertEquals(30, player.getHp());
        assertEquals("The knight's thrust scrapes past", out.lines().get(0));
    }

    @Test
    void lifestealStrike_onHit_healsSelfByDamageDealt() {
        Player player = new Player("Wylder", 30, 5);
        Monster aldrich = new Monster("Aldrich", 48, 0);
        aldrich.takeDamage(20);

        new LifestealStrike(0.45, 6, "Aldrich drinks your life", "Aldrich's scythe whistles wide")
                .retaliate(player, aldrich, new ScriptedDice(true, 0), new RecordingOutput());

        assertEquals(24, player.getHp());
        assertEquals(34, aldrich.getHp());
    }

    @Test
    void healSelf_raisesSelfHp_andDealsNoPlayerDamage() {
        Player player = new Player("Wylder", 30, 5);
        Monster lothric = new Monster("Lothric", 70, 0);
        lothric.takeDamage(30);

        new HealSelf(8, "Lothric weaves a healing miracle")
                .retaliate(player, lothric, new ScriptedDice(true, 0), new RecordingOutput());

        assertEquals(30, player.getHp());
        assertEquals(48, lothric.getHp());
    }

    @Test
    void composite_runsEveryPartInOrder() {
        Player player = new Player("Wylder", 30, 5);
        Monster boss = new Monster("Boss", 50, 0);

        new CompositeRetaliation(List.of(
                new Strike(1.0, 5, "First hit", "miss"),
                new Strike(1.0, 7, "Second hit", "miss")))
                .retaliate(player, boss, new ScriptedDice(true, 0), new RecordingOutput());

        assertEquals(18, player.getHp());
    }

    @Test
    void multiStrike_landsEveryHitWhenAllRollsSucceed() {
        Player player = new Player("Wylder", 30, 5);
        Monster boss = new Monster("Soul of Cinder", 90, 0);

        new MultiStrike(6, 0.35, 5, "A Sunlight Spear strikes you", "A Sunlight Spear shatters wide")
                .retaliate(player, boss, new ScriptedDice(true, 0), new RecordingOutput());

        assertEquals(0, player.getHp());
    }

    @Test
    void randomRetaliation_neverPicksTheSameOptionTwiceInARow() {
        Player player = new Player("Wylder", 30, 5);
        Monster boss = new Monster("Soul of Cinder", 90, 0);
        RecordingOutput out = new RecordingOutput();

        Retaliation random = new RandomRetaliation(List.of(
                new Strike(1.0, 1, "alpha", "missA"),
                new Strike(1.0, 1, "beta", "missB")), new ScriptedDice(true, 0));
        DiceRoller dice = new ScriptedDice(true, 0);

        random.retaliate(player, boss, dice, out);
        random.retaliate(player, boss, dice, out);
        random.retaliate(player, boss, dice, out);

        assertTrue(out.lines().get(0).startsWith("alpha"));
        assertTrue(out.lines().get(1).startsWith("beta"));
        assertTrue(out.lines().get(2).startsWith("alpha"));
    }
}