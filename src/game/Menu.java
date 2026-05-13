package game;
import java.awt.*;
import javax.swing.*;

public class Menu {
    public JPanel root = new JPanel(new BorderLayout());

    public JLabel title = new JLabel("SpaceShip");
    public JLabel lastScore;
    public JLabel bestScore;
    public JButton game_button = createMenuButton("Új játék");
    public JButton stats_button = createMenuButton("Statisztikák");
    public JButton exit_button = createMenuButton("Kilépés");

    public JFrame frame;


    public JPanel centerPanel = new JPanel();

    public Menu(JFrame frame,Statistic stats){
        this.frame=frame;
        root.setPreferredSize(new Dimension(1200, 800));

        title.setFont(new Font("Arial", Font.BOLD, 48));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        lastScore = new JLabel("legutóbbi pontszám: "+(int)stats.lastScore);
        bestScore = new JLabel("legjobb pontszám: "+(int)stats.bestScore);

        lastScore.setAlignmentX(Component.CENTER_ALIGNMENT);
        bestScore.setAlignmentX(Component.CENTER_ALIGNMENT);

        game_button.addActionListener(e -> switchToGame(stats));
        stats_button.addActionListener(e-> switchToStatsMenu(stats));
        exit_button.addActionListener(e -> System.exit(0));

    }

    public void render() {

        root.add(title, BorderLayout.NORTH);

        centerPanel.add(Box.createVerticalStrut(40));

        centerPanel.add(lastScore);
        centerPanel.add(bestScore);
        centerPanel.add(Box.createVerticalStrut(40));

        centerPanel.add(game_button);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(stats_button);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(exit_button);

        root.add(centerPanel, BorderLayout.CENTER);

        frame.setContentPane(root);
        frame.pack();
        frame.revalidate();
        frame.repaint();
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(300, 60));
        button.setBackground(new Color(255,0,0));
        button.setMaximumSize(new Dimension(300, 60));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setFont(new Font("Arial", Font.PLAIN, 24));
        button.setForeground(new Color(255,255,255));
        button.setFocusable(false); 
        return button;
    }

    private void switchToGame(Statistic stats) {
        Game game = new Game(frame,stats);
        game.render();
    }

    private void switchToStatsMenu(Statistic stats) {
        StatisticsMenu statMenu= new StatisticsMenu(frame,stats);
        statMenu.render();
    }
}
