package model.entity;

import model.GameManager;

import java.awt.*;
import java.awt.image.BufferedImage;

public abstract class Entity {


    protected BufferedImage up1, up2, up3, down1, down2, down3, left1, left2, right1, right2;   //Des variables pour stocker les images
    protected String direction;     //Contiendra la direction de l'entité

    protected int spriteCounter = 0;    //Pour gérer les sprites de l'entités quand elle est animée
    protected int spriteNum = 1;        //Pour gérer les sprites de l'entités quand elle est animée
    protected Rectangle solidArea;      //La zone de colision de l'entité

    /**
     * Vérifie si l'entité peut bouger ou non
     * @param direction La direction de déplacement
     * @param indexTab L'index de l'entité dans le tableau des entités
     * @param gameM le GameManager
     * @param entityCoordonate Les coordonées et la vitesse de l'entité
     * @return Renvoie si l'entité peut bouger ou non
     */
    public abstract boolean canMove(String direction, int indexTab, GameManager gameM, int[] entityCoordonate);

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

    /**
     * Charge les images de l'entité
     */
    public abstract void loadImage();

}
