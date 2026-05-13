package game;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Game extends JPanel{

    public Player player;
    public Timer gameTimer;
    public ArrayList<Asteroid> asteroids;
    public ArrayList<Bullet> bullets;
    public double time;
    public JFrame frame;
    public Statistic stats;
    public int cooldown;
    Game panel;

    public static BufferedImage background;

    static{
        try{
            background=ImageIO.read(new File("images/Background.png"));
        }catch (Exception e){
            System.out.println("Failed to load Background.png");
            e.printStackTrace();
        }
    }


    public Game(JFrame frame,Statistic stats){
        this.stats=stats;
        this.stats.lastScore=0;
        this.frame=frame;
        panel=this;
        player = new Player(400,300,panel);
        asteroids = new ArrayList<>();
        bullets = new ArrayList<>();
        time=0;
        gameTimer= new Timer();

        gameLogic();
    }

    public void gameLogic(){
        gameTimer.schedule(new TimerTask() {
            @Override
            public void run(){

                movingObjects();

                collisionTests();

                time+=0.017;
                cooldown+=1;

                if(Math.round(time*100)%Math.round(170/log2((int)time+4)) == 0){
                    asteroids.add(new Asteroid(panel,time));
                }
                
                asteroids.removeIf(asteroid -> asteroid.cords.x<-75);

                bullets.removeIf(bullet -> bullet.cords.x>1200);

                repaint();
            }
        }, 0,17);
    }


    public void collisionTests(){
        for(Asteroid asteroid: new ArrayList<>(asteroids)){

            if(player.hitbox.intersects(asteroid.hitbox)){
                gameTimer.cancel();
                save();
                Menu menu = new Menu(frame,stats);
                menu.render();
            }

            for(Bullet bullet: new ArrayList<>(bullets)){
                if(bullet.hitbox.intersects(asteroid.hitbox)){
                    bullets.remove(bullet);
                    asteroid.health-=1;
                    if(asteroid.health==0){
                        stats.asteroidsDestroyed+=1;
                        asteroids.remove(asteroid);
                        if(asteroid.size==Size.SMALL){
                            stats.lastScore+=5;
                        }
                        if(asteroid.size==Size.MEDIUM){
                            stats.lastScore+=10;
                        }
                    }
                }
            }
        }

        asteroids.removeIf(asteroid -> asteroid.health<=0);

    }

    public void movingObjects(){
        player.set();
        for(Asteroid asteroid : asteroids){
            asteroid.set();
        }
        for(Bullet bullet: bullets){
            bullet.set();
        }
    }

    public void save(){
        stats.lastScore+=time;
        stats.bestScore=stats.bestScore>stats.lastScore ? stats.bestScore : stats.lastScore;
        stats.numberOfGames+=1;
        stats.playTime+=time;
        stats.allScore+=stats.lastScore;

        stats.write();
    }


    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        Graphics2D gtd = (Graphics2D) g;

        gtd.drawImage(background, 0, 0, getWidth(), getHeight(), null);

        player.draw(gtd);

        asteroids.forEach(asteroid -> asteroid.draw(gtd));

        bullets.forEach(bullet -> bullet.draw(gtd));

    }



    public void render(){
        this.setPreferredSize(new Dimension(1200,800));
        frame.setContentPane(this);
        frame.pack();
        frame.revalidate();
        frame.repaint();
        frame.addKeyListener(new KeyChecker(this));
    }



    

    public int log2(int N){
        int result = (int)(Math.log(N) / Math.log(2));
        return result;
    }


    public void KeyPressed(KeyEvent e) {
        if(e.getKeyChar()=='a'){player.keyLeft = true;}
        if(e.getKeyChar()=='w'){player.keyUp = true;}
        if(e.getKeyChar()=='s'){player.keyDown = true;}
        if(e.getKeyChar()=='d'){player.keyRight = true;}
        if(e.getKeyCode()==KeyEvent.VK_SPACE & cooldown>29){
            bullets.add(new Bullet(this,Player.cords)); 
            cooldown=0;
        }
        
        if(e.getKeyCode()==KeyEvent.VK_ESCAPE){
            gameTimer.cancel();
            System.exit(0);
        }
    }

    public void KeyReleased(KeyEvent e) {
        if(e.getKeyChar()=='a'){player.keyLeft = false;}
        if(e.getKeyChar()=='w'){player.keyUp = false;}
        if(e.getKeyChar()=='s'){player.keyDown = false;}
        if(e.getKeyChar()=='d'){player.keyRight = false;}
    }
}
