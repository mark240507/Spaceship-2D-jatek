package tests;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import javax.swing.*;
import java.awt.*;

import game.*;

public class StatisticsMenuTest {

    JFrame frame;
    Statistic stats;
    StatisticsMenu menu;

    @BeforeEach
    public void setup() {
        frame = new JFrame();
        stats = new Statistic();

        stats.lastScore = 12;
        stats.bestScore = 50;
        stats.asteroidsDestroyed = 7;
        stats.numberOfGames = 3;
        stats.playTime = 90;
        stats.allScore = 1000;

        menu = new StatisticsMenu(frame, stats);
    }

    @Test
    public void testLayoutsAreCorrect() {
        assertTrue(menu.root.getLayout() instanceof BorderLayout);
        assertTrue(menu.centerWrapper.getLayout() instanceof GridBagLayout);
        assertTrue(menu.topPanel.getLayout() instanceof BorderLayout);
    }

    @Test
    public void testExitButtonExists() {
        assertNotNull(menu.exitButton);
        assertEquals("Back", menu.exitButton.getText());
        assertTrue(menu.exitButton.getActionListeners().length > 0,
                "Exit button must have an ActionListener");
    }

    @Test
    public void testTableExistsAndHasCorrectData() {
        Component comp = ((BorderLayout) menu.topPanel.getLayout()).getLayoutComponent(BorderLayout.CENTER);
        assertNotNull(comp);
        assertTrue(comp instanceof JScrollPane);

        JScrollPane scroll = (JScrollPane) comp;
        JViewport viewport = scroll.getViewport();
        Component tableComp = viewport.getView();

        assertTrue(tableComp instanceof JTable);
        JTable table = (JTable) tableComp;

        assertEquals(6, table.getRowCount());
        assertEquals(2, table.getColumnCount());

        assertEquals("Legutóbbi pontszám", table.getValueAt(0, 0));
        assertEquals("12", table.getValueAt(0, 1));
    }

    @Test
    public void testTableFontIsCorrect() {
        JScrollPane scroll = (JScrollPane) ((BorderLayout) menu.topPanel.getLayout())
                .getLayoutComponent(BorderLayout.CENTER);

        JTable table = (JTable) scroll.getViewport().getView();

        assertEquals(24, table.getFont().getSize());

        assertEquals(26, table.getTableHeader().getFont().getSize());
    }

    @Test
    public void testRenderBuildsComponentHierarchy() {
        assertDoesNotThrow(() -> menu.render());

        Component center = ((BorderLayout) menu.root.getLayout())
                .getLayoutComponent(BorderLayout.CENTER);
        Component south = ((BorderLayout) menu.root.getLayout())
                .getLayoutComponent(BorderLayout.SOUTH);

        assertNotNull(center);
        assertNotNull(south);

        assertTrue(center instanceof JPanel);
        assertTrue(south instanceof JPanel);
    }
}
