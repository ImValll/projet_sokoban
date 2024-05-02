package model.entity;

import view.GamePanel;
import controller.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Block extends Entity {

    /**
     * Constructeur de Block, appelle la fonction qui charge l'image
     */
    public Block() {

        loadImage();
    }

    /**
     * Définit les paramètres par défauts du block
     * @param xBlock La coordonées en x du coté gauche de sa hitbox
     * @param yBlock La coordonées en y du coté du haut de sa hitbox
     * @param widthBlock la largeur de sa hitbox
     * @param heightBlock la hauteur de sa hitbox
     */
    @Override
    public void setDefaultValues(int xBlock, int yBlock, int widthBlock, int heightBlock) {
        solidArea = new Rectangle(xBlock, yBlock, widthBlock, heightBlock);
        direction = "static";
    }

    /**
     * Charge l'image du block
     */
    @Override
    public void loadImage() {

        try {
            up1 = ImageIO.read(getClass().getResourceAsStream("/entity/block_01.png"));
        }catch(IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Getter de l'image du block
     * @return renvoie l'image du block
     */
    @Override
    public BufferedImage getImage() {
        return up1;
    }
}