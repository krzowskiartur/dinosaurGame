import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import static java.lang.Thread.*;

public class Game extends Thread{ //thread to klasa wontku -> wątek

    boolean isStarted;
    JFrame frame;
    BufferedImage dino;
    BufferedImage cactus;
    int[] cactuses;
    Random random; //adres
    boolean isJumping;
    int levelUp;
    int levelDown;
    int dinoJump;
    int points;
    public Game(JFrame frame){
        this.frame = frame;
        try {
            random = new Random();
            dino = ImageIO.read(new File("dino.bmp"));
            cactus= ImageIO.read(new File("kaktus.bmp"));
            cactuses = new int[3];
            cactuses[0] = 800+random.nextInt(1000);
            for(int i=1; i<cactuses.length; i++)
            {
                cactuses[i] = cactuses[i-1]+random.nextInt(1000);

            }
            isStarted = false;
            isJumping = false;
            levelUp = 0;
            levelDown = 0;
            dinoJump = 0;
            points = 0;
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void startGame()
    {
        this.isStarted = true;
        start();
    }

    public void run()
    {
        while(isStarted)
        {
            frame.repaint();
            try {
                sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    void printFrame(Graphics g)  {
        if(isStarted)
        {
            executeJump();
            for(int i=0; i<cactuses.length; i++)
            {
                cactuses[i] = cactuses[i] -40;
                if(cactuses[i]<0)
                {
                    cactuses[i]= 800+random.nextInt(1000);
                }
                g.drawImage(cactus,cactuses[i],200,frame);
            }
            g.drawImage(dino,100,200-(dinoJump*40),frame);

            if(dinoJump<3) //blisko ziemi
            {
                for(int i=0; i<cactuses.length; i++)
                {
                    if(80 <= cactuses[i] && cactuses[i] <= 120)
                    {
                        isStarted = false;
                    }
                }
            }
            points++;
            if(!isStarted)
            {

                try {
                    BufferedWriter writer = new BufferedWriter(new FileWriter("wyniki.txt", true));
                    writer.append(points+"\n");
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }

            }
        }

    }

    private void executeJump()
    {
        if(isJumping)
        {
            if(levelUp>0)
            {
                levelUp--;
                dinoJump++;
            }
            else if(levelDown>0) {
                levelDown--;
                dinoJump--;
            }
            else
            {
                isJumping = false;
            }


        }
    }

    public void jump()
    {
        if(!isJumping)
        {
            isJumping = true;
            levelUp = 5;
            levelDown = 5;
        }
    }

    public int getPoints() {
        return points;
    }
}
