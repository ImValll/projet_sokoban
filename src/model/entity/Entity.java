package model.entity;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public abstract class Entity {


    protected BufferedImage up1, up2, up3, down1, down2, down3, left1, left2, right1, right2;
    protected String direction;

    protected int spriteCounter = 0;
    protected int spriteNum = 1;
    protected Rectangle solidArea;
    protected boolean collisionOn = false;

    /**
     * Getter de la direction
     * @return Renvoie la direction de l'entité
     */
    public String getDirection() {
        return direction;
    }

    /**
     * Setter de la direction
     * @param direction La nouvelle direction de l'entité
     */
    public void setDirection(String direction) {
        this.direction = direction;
    }

    /**
     * Getter de la hitbox de l'entité
     * @return Renvoie le rectangle de l'entité du block
     */
    public Rectangle getSolidArea() {
        return solidArea;
    }

    /**
     * Définit les paramètres par défaut de l'entité
     */
    public void setDefaultValues() {

    }

    /**
     * Getter de l'image de l'entité
     * @param string String pour sélectionner une image en particulier (en fonction de la direction par exemple)
     * @return Renvoie l'image demandée
     */
    public BufferedImage getImage(String string) {
        return null;
    }

    /**
     * Getter de l'image de l'entité
     * @return Renvoie l'image de l'entité par défaut
     */
    public abstract BufferedImage getImage();

    /**
     * Définit les colision de l'entité
     * @param collisionOn Booléen pour activer ou non la collision de l'entité
     */
    public void setCollisionOn(boolean collisionOn) {
        this.collisionOn = collisionOn;
    }

    /**
     * Getter du numéro de Sprite
     * @return Renvoie le numéro du sprite de l'entité
     */
    public int getSpriteNum() {
        return spriteNum;
    }

    /**
     * Setter du numéro de sprite
     * @param spriteNum Le numéro du sprite à définir
     */
    public void setSpriteNum(int spriteNum) {
        this.spriteNum = spriteNum;
    }

    /**
     * Getter du compteur de sprite
     * @return Renvoie le compteur de sprite
     */
    public int getSpriteCounter() {
        return spriteCounter;
    }

    /**
     * Setter du compteur de sprite
     * @param spriteCounter La nouvelle valeur du compteur de sprite
     */
    public void setSpriteCounter(int spriteCounter) {
        this.spriteCounter = spriteCounter;
    }

    /**
     * Définit les valeur par défaut de l'entité
     * @param xRectangle La coordonée en x du coté gauche de la hitbox de l'entité
     * @param yRectangle La coordonée en y du coté du haut de la hitbox de l'entité
     * @param widthRectangle la largeur de la hitbox de l'entité
     * @param heightRectangle la hauteur de la hitbox de l'entité
     */
    public abstract void setDefaultValues(int xRectangle, int yRectangle, int widthRectangle, int heightRectangle);

    public abstract void loadImage();

}
