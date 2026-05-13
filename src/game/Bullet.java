package game;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

public class Bullet {
    public Coordinates cords;
    public Game panel;
    public Rectangle hitbox;

    static BufferedImage image;

    static{
        try{
            image=ImageIO.read(new File("images/Bullet.png"));
        }catch (Exception e){
            System.out.println("Failed to load Bullet.png");
            e.printStackTrace();
        }
    }

    public Bullet(Game panel,Coordinates cords){
        this.cords=new Coordinates();
        this.panel=panel;
        this.cords.x+=cords.x+cords.width;
        this.cords.y+=cords.y+cords.height/2;
        this.cords.height=5;
        this.cords.width=15;
        hitbox=new Rectangle(this.cords.x,this.cords.y,this.cords.width,this.cords.height);
    }

    public void set(){
        cords.x += 10;
        hitbox.x=cords.x;
    }

    public void draw(Graphics2D gtd){
        gtd.drawImage(image, cords.x, cords.y, cords.width, cords.height, null);
    }
}
