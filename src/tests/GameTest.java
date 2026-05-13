package tests;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.awt.event.KeyEvent;

import javax.swing.JFrame;

import game.*;

public class GameTest {

    JFrame frame;
    Statistic stats;
    Game game;

    @BeforeEach
    public void setup() {
        frame = new JFrame();
        stats = new Statistic();

        stats.lastScore = 0;
        stats.bestScore = 0;
        stats.asteroidsDestroyed = 0;
        stats.numberOfGames = 0;
        stats.playTime = 0;
        stats.allScore = 0;

        game = new Game(frame, stats);

        game.gameTimer.cancel();
    }

    @Test
    public void testGameInitialization() {
        assertNotNull(game.player);
        assertNotNull(game.asteroids);
        assertNotNull(game.bullets);
        assertEquals(0, game.time);
    }

    @Test
    public void testRenderReplacesContentPane() {
        game.render();
        assertEquals(game, frame.getContentPane());
    }

    @Test
    public void testBackgroundImageLoaded() {
        assertNotNull(Game.background, "Background image should be loaded by static block");
    }

    @Test
    public void testLog2Function() {
        assertEquals(0, game.log2(1));
        assertEquals(1, game.log2(2));
        assertEquals(2, game.log2(4));
        assertEquals(3, game.log2(8));
    }

    @Test
    public void testMovingObjectsMovesAsteroids() {
        Asteroid a = new Asteroid(game, 0);
        a.cords.x = 500;

        game.asteroids.add(a);
        game.movingObjects();

        assertTrue(a.cords.x < 500, "Asteroid should have moved left");
    }

    @Test
    public void testMovingObjectsMovesBullets() {
        Bullet b = new Bullet(game, Player.cords);
        b.cords.x = 100;

        game.bullets.add(b);
        game.movingObjects();

        assertTrue(b.cords.x > 100, "Bullet should have moved right");
    }

    

    @Test
    public void testSaveUpdatesStatistics() {
        stats.lastScore = 0;
        game.time = 10;

        game.save();

        assertEquals(10, stats.lastScore);
        assertEquals(10, stats.playTime);
        assertEquals(1, stats.numberOfGames);
        assertEquals(10, stats.allScore);
    }


    @Test
    public void testKeyPressedAddsBulletOnSpace() {
        int initial = game.bullets.size();
        game.cooldown=30;

        KeyEvent ev = new KeyEvent(game, 0, 0, 0, KeyEvent.VK_SPACE, ' ');
        game.KeyPressed(ev);

        assertEquals(initial + 1, game.bullets.size(), "Pressing SPACE should add a bullet");
    }

    @Test
    public void testPlayerMovementKeys() {
        KeyEvent left = new KeyEvent(game, 0, 0, 0, KeyEvent.VK_A, 'a');
        KeyEvent up = new KeyEvent(game, 0, 0, 0, KeyEvent.VK_W, 'w');

        game.KeyPressed(left);
        game.KeyPressed(up);

        assertTrue(game.player.keyLeft);
        assertTrue(game.player.keyUp);

        game.KeyReleased(left);
        game.KeyReleased(up);

        assertFalse(game.player.keyLeft);
        assertFalse(game.player.keyUp);
    }
}
