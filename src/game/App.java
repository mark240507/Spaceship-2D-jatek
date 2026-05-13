package game;

import javax.swing.JFrame;

public class App {

    public static void main(String[] args) throws Exception {
        JFrame frame= new JFrame("SpaceShip");
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Statistic stats= new Statistic();
        Menu menu = new Menu(frame,stats);
        menu.render();
        frame.setVisible(true);    
    }
}
