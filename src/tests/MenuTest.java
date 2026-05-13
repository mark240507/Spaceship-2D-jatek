package tests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.awt.*;

import game.*;
import game.Menu;

public class MenuTest {

    JFrame frame;
    Statistic stats;
    Menu menu;

    @BeforeEach
    public void setup() {
        frame = new JFrame();
        stats = new Statistic();
        stats.lastScore = 123;
        stats.bestScore = 999;

        menu = new Menu(frame, stats);
    }

    @Test
    public void testLabelsInitializedCorrectly() {
        assertEquals("legutóbbi pontszám: 123", menu.lastScore.getText());
        assertEquals("legjobb pontszám: 999", menu.bestScore.getText());
    }

    @Test
    public void testMenuButtonsExist() {
        assertNotNull(menu.game_button);
        assertNotNull(menu.stats_button);
        assertNotNull(menu.exit_button);
    }

    @Test
    public void testMenuLayoutSetup() {
        assertTrue(menu.root.getLayout() instanceof BorderLayout);
        assertTrue(menu.centerPanel.getLayout() instanceof BoxLayout);
    }

    @Test
    public void testRenderAddsComponentsToRoot() {
        menu.render();
        
        Component north = ((BorderLayout) menu.root.getLayout())
                            .getLayoutComponent(BorderLayout.NORTH);
        assertTrue(north instanceof JLabel);
        
        Component center = ((BorderLayout) menu.root.getLayout())
                            .getLayoutComponent(BorderLayout.CENTER);
        assertTrue(center instanceof JPanel);
        
        Component[] comps = menu.centerPanel.getComponents();
        
        assertTrue(java.util.Arrays.asList(comps).contains(menu.lastScore));
        assertTrue(java.util.Arrays.asList(comps).contains(menu.bestScore));
        assertTrue(java.util.Arrays.asList(comps).contains(menu.game_button));
        assertTrue(java.util.Arrays.asList(comps).contains(menu.stats_button));
        assertTrue(java.util.Arrays.asList(comps).contains(menu.exit_button));
    }


    @Test
    public void testGameButtonHasActionListener() {
        assertTrue(menu.game_button.getActionListeners().length > 0);
    }

    @Test
    public void testStatsButtonHasActionListener() {
        assertTrue(menu.stats_button.getActionListeners().length > 0);
    }

    @Test
    public void testExitButtonHasActionListener() {
        assertTrue(menu.exit_button.getActionListeners().length > 0);
    }
}
