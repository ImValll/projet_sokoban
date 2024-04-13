package model.entity;

import view.GamePanel;
import controller.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Block extends Entity {


    public Block() {

        getBlockImage();
    }

    public void setDefaultValues(int xBlock, int yBlock, int widthBlock, int heightBlock) {
        solidArea = new Rectangle(xBlock, yBlock, widthBlock, heightBlock);
        direction = "static";
    }

    public void getBlockImage() {

        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/player/player_up_1.png"));
        }catch(IOException e) {
            e.printStackTrace();
        }
    }

    public BufferedImage getImage() {
        return up1;
    }
}