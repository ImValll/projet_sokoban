package model.tiles;

import java.awt.image.BufferedImage;

public class Tile {

    protected BufferedImage image;          //Image de la tile
    protected boolean collision = false;    //Si la tile a une collision ou non
    protected boolean finish = false;       //si la tile est une plaque de pression
    protected boolean exit = false;         //Si la tile est la porte de sortie ouverte

    /**
     * Getter de collision
     * @return Renvoie si la tile a une collision d'activée ou non
     */
    public boolean isCollision() {
        return collision;
    }

    /**
     * Getter de l'image de la tile
     * @return Renvoie l'image de la tile
     */
    public BufferedImage getImage() {
        return image;
    }

    /**
     * Getter de exit
     * @return Renvoie si la tile correspond à la porte de sortie ouverte
     */
    public boolean isExit() {
        return exit;
    }
}
