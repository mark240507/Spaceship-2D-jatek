package game;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

public class Player {

    public Game panel;
    public static Coordinates cords;
    public Rectangle hitbox;

    public double xspeed;
    public double yspeed;


    public boolean keyLeft;
    public boolean keyRight;
    public boolean keyUp;
    public boolean keyDown;

    public static BufferedImage image;

    static{
        try{
            image=ImageIO.read(new File("images/SpaceShip.png"));
        }catch (Exception e){
            System.out.println("Failed to load SpaceShip.png");
            e.printStackTrace();
        }
    }

    public Player(int x, int y , Game panel){
        cords=new Coordinates();
        this.panel=panel;
        cords.x=x;
        cords.y=y;
        cords.width=50;
        cords.height=50;
        hitbox=new Rectangle(cords.x,cords.y,cords.width,cords.height);
    }

    public void set(){

        // Left Right movement
        if(keyLeft && keyRight || !keyLeft && !keyRight){
            xspeed *= 0.8;
        }else if(keyLeft && !keyRight){
            xspeed--;
        }else if(keyRight && !keyLeft){
            xspeed++;
        }


        if(xspeed>0 && xspeed < 0.75){
            xspeed=0;
        }
        if(xspeed<0 && xspeed > -0.75){
            xspeed=0;
        }
        if(xspeed > 7){
            xspeed=7;
        }
        if(xspeed <-7){
            xspeed=-7;
        }


        // UP, Down movement
        if(keyUp && keyDown || !keyUp && !keyDown){
            yspeed *= 0.8;
        }else if(keyUp && !keyDown){
            yspeed--;
        }else if(keyDown && !keyUp){
            yspeed++;
        }


        if(yspeed>0 && yspeed < 0.75){
            yspeed=0;
        }
        if(yspeed<0 && yspeed > -0.75){
            yspeed=0;
        }
        if(yspeed > 7){
            yspeed=7;
        }
        if(yspeed <-7){
            yspeed=-7;
        }

        if(cords.x>=0 && xspeed<0||cords.x<1200-cords.width && xspeed>0){
            cords.x+=xspeed;
        }
        if(cords.y>=0 && yspeed<0||cords.y<800-cords.height && yspeed>0){
            cords.y+=yspeed;
        }



        
        hitbox.x=cords.x;
        hitbox.y=cords.y;
    }

    public void draw(Graphics2D gtd){
        gtd.drawImage(image, cords.x, cords.y, cords.width, cords.height, null);
    }
}
