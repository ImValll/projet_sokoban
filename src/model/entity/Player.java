package model.entity;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends Entity {


    public Player() {
        getPlayerImage();
    }

    @Override
    public void setDefaultValues(int xRectangle, int yRectangle, int widthRectangle, int heightRectangle) {
        this.solidArea = new Rectangle(xRectangle, yRectangle, widthRectangle, heightRectangle);
        direction = "static";
    }

    public void getPlayerImage() {

        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/entity/player_up_01.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/entity/player_up_02.png"));
            up3 = ImageIO.read(getClass().getResourceAsStream("/entity/player_up_03.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/entity/player_down_01.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/entity/player_down_02.png"));
            down3 = ImageIO.read(getClass().getResourceAsStream("/entity/player_down_03.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/entity/player_left_01.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/entity/player_left_02.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/entity/player_right_01.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/entity/player_right_02.png"));
        }catch(IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public BufferedImage getImage(String direct) {

        BufferedImage image = null;

        switch (direct) {
            case "up":
                if(spriteNum == 1) {
                    image = up1;
                }
                else if(spriteNum == 2) {
                    image = up2;
                }
                else if(spriteNum == 3) {
                    image = up1;
                }
                else if(spriteNum == 4) {
                    image = up3;
                }
                break;
            case "down":
                if(spriteNum == 1) {
                    image = down1;
                }
                else if(spriteNum == 2) {
                    image = down2;
                }
                else if(spriteNum == 3) {
                    image = down1;
                }
                else if(spriteNum == 4) {
                    image = down3;
                }
                break;
            case "left":
                if(spriteNum == 1 || spriteNum == 3) {
                    image = left1;
                }
                else if(spriteNum == 2 || spriteNum == 4) {
                    image = left2;
                }
                break;
            case "right":
                if(spriteNum == 1 || spriteNum == 3) {
                    image = right1;
                }
                else if(spriteNum == 2 || spriteNum == 4) {
                    image = right2;
                }
                break;
            case "static":
                image = down1;
                break;
        }

        return image;
    }

}
