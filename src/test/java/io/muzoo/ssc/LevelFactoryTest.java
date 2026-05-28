package io.muzoo.ssc;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class LevelFactoryTest {

    @Test
    void dungeonFactory_producesPlayableLevel() {
        assertPlayable(new DungeonLevelFactory().create());
    }

    @Test
    void cathedralFactory_producesPlayableLevel() {
        assertPlayable(new CathedralLevelFactory().create());
    }

    @Test
    void kilnFactory_producesPlayableLevel() {
        assertPlayable(new KilnLevelFactory().create());
    }

    @Test
    void each_levelStartsIncomplete() {
        Player p = new Player("Tester", 30, 5);
        for (LevelFactory factory : List.of(
                new DungeonLevelFactory(),
                new CathedralLevelFactory(),
                new KilnLevelFactory())) {
            Level level = factory.create();
            assertFalse(level.isComplete(p, level.getStartRoom()));
        }
    }

    @Test
    void each_factoryProducesFreshIndependentLevels() {
        for (LevelFactory factory : List.of(
                new DungeonLevelFactory(),
                new CathedralLevelFactory(),
                new KilnLevelFactory())) {
            Level a = factory.create();
            Level b = factory.create();
            assertNotSame(a.getStartRoom(), b.getStartRoom());
        }
    }

    private void assertPlayable(Level level) {
        assertNotNull(level.getStartRoom());
        assertFalse(level.getRooms().isEmpty());
        assertNotNull(level.getObjective());
        assertFalse(level.getName().isBlank());
        assertTrue(level.getRooms().contains(level.getStartRoom()));
    }
}
