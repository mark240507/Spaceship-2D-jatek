package game;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Random;
import javax.imageio.ImageIO;

enum Size{
    SMALL,
    MEDIUM,
    LARGE
}

public class Asteroid {
    public Size size;
    public Coordinates cords;
    public int health;
    public int speed;
    public Game panel;
    public Rectangle hitbox;
    public static Random r = new Random();

    public static BufferedImage image;

    static{
        try{
            image=ImageIO.read(new File("images/Asteroid.png"));
        }catch (Exception e){
            System.out.println("Failed to load Asteroid.png");
            e.printStackTrace();
        }
    }

    public Asteroid(Game panel, double time){
        this.panel=panel;

        cords=new Coordinates();

        size=Size.values()[r.nextInt(Size.values().length)];

        setStatsBySize();

        cords.x=1300;
        cords.y=r.nextInt(25,700);
        speed=r.nextInt(1+(int)Math.log10((int)time),4+(int)Math.log10((int)time));
        hitbox=new Rectangle(cords.x,cords.y,cords.width,cords.height);
    }

    public void setStatsBySize(){
        switch (size) {
            case SMALL:
                cords.height=25;
                cords.width=25;
                health=1;
                break;
            case MEDIUM:
                cords.height=50;
                cords.width=50;
                health=2;
                break;
            case LARGE:
                cords.height=75;
                cords.width=75;
                health=10000;
                break;
        }
    }

    public void set(){
        cords.x-=speed;
        hitbox.x=cords.x;
    }

    public void draw(Graphics2D gtd){
        gtd.drawImage(image, cords.x, cords.y, cords.width, cords.height, null);
    }

}
