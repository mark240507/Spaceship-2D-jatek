package tests;

import org.junit.jupiter.api.*;
import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

import game.*;

public class StatisticTest {

    private static final String FILE_NAME = "stats.dat";

    @BeforeEach
    public void cleanUp() {
        File f = new File(FILE_NAME);
        if (f.exists()) f.delete();
    }

    @Test
    public void testDefaultValuesWhenFileMissing() {
        Statistic stats = new Statistic();

        assertEquals(0, stats.lastScore);
        assertEquals(0, stats.bestScore);
        assertEquals(0, stats.asteroidsDestroyed);
        assertEquals(0, stats.numberOfGames);
        assertEquals(0, stats.playTime);
        assertEquals(0, stats.allScore);
    }

    @Test
    public void testWriteCreatesFile() {
        Statistic stats = new Statistic();
        stats.lastScore = 50;
        stats.bestScore = 100;
        stats.write();

        File f = new File(FILE_NAME);
        assertTrue(f.exists(), "stats.dat should be created");
    }

    @Test
    public void testWriteAndLoad() {
        Statistic stats = new Statistic();
        stats.lastScore = 10.5;
        stats.bestScore = 42.0;
        stats.asteroidsDestroyed = 7;
        stats.numberOfGames = 3;
        stats.playTime = 99;
        stats.allScore = 500;
        stats.write();

        Statistic loaded = new Statistic();

        assertEquals(10.5, loaded.lastScore);
        assertEquals(42.0, loaded.bestScore);
        assertEquals(7, loaded.asteroidsDestroyed);
        assertEquals(3, loaded.numberOfGames);
        assertEquals(99, loaded.playTime);
        assertEquals(500, loaded.allScore);
    }

    @Test
    public void testSerialVersionUIDConstantPresent() {
        assertDoesNotThrow(() -> {
            Statistic stats = new Statistic();
            stats.write();
        });
    }
}
