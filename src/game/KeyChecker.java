package game;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyChecker extends KeyAdapter {
    Game panel;
    
    public KeyChecker(Game panel){
        this.panel=panel;
    }


    @Override
    public void keyPressed(KeyEvent e){
        panel.KeyPressed(e);
    }

    @Override
    public void keyReleased(KeyEvent e){
        panel.KeyReleased(e);
    }
}
