package game;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class StatisticsMenu {

    public JPanel root = new JPanel(new BorderLayout());
    public JButton exitButton = new JButton("Back");
    public JPanel exitWrapper;
    public JPanel topPanel = new JPanel();
    public JPanel centerWrapper = new JPanel();
    public JFrame frame;

    public StatisticsMenu(JFrame frame, Statistic stats) {

        this.frame = frame;
        root.setPreferredSize(new Dimension(1200, 800));


        String[][] data = {
            {"Legutóbbi pontszám", String.valueOf((int) stats.lastScore)},
            {"Legjobb pontszám", String.valueOf((int) stats.bestScore)},
            {"Szétlőtt aszteroida", String.valueOf(stats.asteroidsDestroyed)},
            {"Lejátszott játékok", String.valueOf(stats.numberOfGames)},
            {"Játékszott idő", String.valueOf(stats.playTime)+" mp"},
            {"Összes pont", String.valueOf(stats.allScore)}
        };

        String[] columnNames = {"Statisztika", "Érték"};


        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 24));
        table.setRowHeight(40);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 26));

        JScrollPane tableScroll = new JScrollPane(table);

        topPanel.setLayout(new BorderLayout());
        topPanel.add(tableScroll, BorderLayout.CENTER);

        centerWrapper.setLayout(new GridBagLayout());


        exitButton.setPreferredSize(new Dimension(300, 60));
        exitButton.setMaximumSize(new Dimension(300, 60));
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.setFont(new Font("Arial", Font.PLAIN, 24));
        exitButton.setBackground(new Color(100,100,100));
        exitButton.setForeground(new Color(255,255,255));
        exitButton.setFocusable(false);
        exitButton.addActionListener(e -> switchToMenu(stats));

        exitWrapper = new JPanel();
    }

    public void render() {

        centerWrapper.add(topPanel);
        exitWrapper.add(exitButton);

        root.add(centerWrapper, BorderLayout.CENTER);
        root.add(exitWrapper, BorderLayout.SOUTH);

        frame.setContentPane(root);
        frame.pack();
        frame.revalidate();
        frame.repaint();
    }
    
    private void switchToMenu(Statistic stats){
        Menu menu=new Menu(frame,stats);
        menu.render();
    }

}
