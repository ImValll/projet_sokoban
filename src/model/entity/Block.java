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

    @Override
    public void setDefaultValues(int xBlock, int yBlock, int widthBlock, int heightBlock) {
        solidArea = new Rectangle(xBlock, yBlock, widthBlock, heightBlock);
        direction = "static";
    }

    public void getBlockImage() {

        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/entity/block_01.png"));
        }catch(IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public BufferedImage getImage() {
        return up1;
    }
}