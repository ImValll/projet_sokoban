package model.entity;

import model.GameManager;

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
     * Vérifie si le bloc peut bouger
     * @param direction La direction de déplacement
     * @param indexTab L'index de l'entité dans le tableau des entités
     * @param gameM le GameManager
     * @param entityCoordonate Les coordonées et la vitesse de l'entité
     * @return Renvoie si le block peut bouger ou non
     */
    @Override
    public boolean canMove(String direction, int indexTab, GameManager gameM, int[] entityCoordonate) {
        boolean collisionOn = false;

        //Vérifie s'il y a un mur devant le block
        if(gameM.getcChecker().checkBlock(this, entityCoordonate, gameM.getTileSize(), gameM.getTileM(), gameM.getMapTileNum(), direction)) {
            collisionOn = true;

        }
        else {
            int i = 0;

            //Parcourt toutes les entités en jeu et s'arrête si elle ont toute été parcourue
            //ou si le block et le joueur ne peuvent pas avancer
            while (i < gameM.getEntityTabSettings().length && !collisionOn) {
                //Vérifie que l'entité sélectionnée n'est pas le block vérifié
                if(i != indexTab) {
                    //Vérifie que le block ne touche pas l'entité s'il avance
                    if(gameM.getcChecker().checkEntityEntity(this, gameM.getEntityTab()[i], direction, entityCoordonate, gameM.getEntityTabSettings()[i])) {
                        collisionOn = true;

                    }
                }
                i++;
            }
        }

        return  !collisionOn;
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