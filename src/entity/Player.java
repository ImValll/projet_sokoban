package entity;

import Main.GamePanel;
import Main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends Entity {

    private GamePanel gp;
    private KeyHandler keyH;

    public Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;

        solidArea = new Rectangle(20, 42, 20, 15);

        setDefaultValues();
        getPlayerImage();
    }

    public void setDefaultValues() {
        x = gp.getTileSize() * 1;
        y = gp.getTileSize() * 1;
        speed = 4;
        direction = "static";
    }

    public void getPlayerImage() {

        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/player/player_up_1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/player/player_up_2.png"));
            up3 = ImageIO.read(getClass().getResourceAsStream("/player/player_up_3.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/player/player_down_1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/player/player_down_2.png"));;
            down3 = ImageIO.read(getClass().getResourceAsStream("/player/player_down_3.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/player/player_left_1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/player/player_left_2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/player/player_right_1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/player/player_right_2.png"));
        }catch(IOException e) {
            e.printStackTrace();
        }
    }


    public void update() {

        if(keyH.isUpPressed() || keyH.isDownPressed() || keyH.isLeftPressed() || keyH.isRightPressed()) {

            if(keyH.isUpPressed()) {
                direction = "up";
            }
            else if(keyH.isDownPressed()) {
                direction = "down";
            }
            else if(keyH.isLeftPressed()) {
                direction = "left";
            }
            else if(keyH.isRightPressed()) {
                direction = "right";
            }

            //CHECK TILE COLLISION
            collisionOn = false;
            gp.getcChecker().checkTile(this);

            //IF COLLISION IS FALSE, PLAYER CAN MOVE
            if(collisionOn == false) {
                switch (direction) {
                    case "up":
                        y -= speed;
                        break;
                    case "down":
                        y += speed;
                        break;
                    case "left":
                        x -= speed;
                        break;
                    case "right":
                        x  += speed;
                        break;
                }
            }

            spriteCounter++;
            if(spriteCounter > 12) {
                if(spriteNum != 4) {
                    spriteNum++;
                }
                else {
                    spriteNum = 1;
                }
                spriteCounter = 0;
            }
        }
        else {
            direction = "static";
        }
    }
    public void draw(Graphics2D g2) {

        BufferedImage image = null;

        switch(direction) {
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

        g2.drawImage(image, x, y, gp.getTileSize(), gp.getTileSize(), null);

    }
}
