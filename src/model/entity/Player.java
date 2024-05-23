package model.entity;

import model.CollisionChecker;
import model.GameManager;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends Entity {


    /**
     * Constructeur de Player
     */
    public Player() {
        loadImage();
    }

    /**
     * Définit les paramètres par défaut du joueur
     * @param xRectangle La coordonée en x du coté gauche de la hitbox de l'entité
     * @param yRectangle La coordonée en y du coté du haut de la hitbox de l'entité
     * @param widthRectangle la largeur de la hitbox de l'entité
     * @param heightRectangle la hauteur de la hitbox de l'entité
     */
    @Override
    public void setDefaultValues(int xRectangle, int yRectangle, int widthRectangle, int heightRectangle) {
        this.solidArea = new Rectangle(xRectangle, yRectangle, widthRectangle, heightRectangle);
        direction = "static";
    }

    /**
     * Vérifie si le joueur peut bouger
     * @param direction La direction de déplacement
     * @param indexTab L'index de l'entité dans le tableau des entités
     * @param gameM le GameManager
     * @param entityCoordonate Les coordonées et la vitesse de l'entité
     * @return Renvoie si le joueur peut bouger ou non
     */
    @Override
    public boolean canMove(String direction, int indexTab, GameManager gameM, int[] entityCoordonate) {
        boolean collisionOn = false;

        if(gameM.getcChecker().checkEntityTile(this, entityCoordonate, gameM.getTileSize(), gameM.getTileM(), gameM.getMapTileNum())) {
            collisionOn = true;
        }
        else {
            boolean avancer = false;
            int i = 0;

            //Parcourt toutes les entités en jeu et s'arrête s'il les as toutes parcouru, si le joueur ne
            // pourra pas avancer ou si le joueur à pu avancer
            while (i < gameM.getEntityTabSettings().length && !collisionOn && !avancer) {

                //Vérifie si l'entité est un block
                if (gameM.getEntityTab()[i] instanceof Block) {

                    //Vérifie si le joueur touche ce block
                    if (gameM.getcChecker().checkEntityEntity(this, gameM.getEntityTab()[i], direction, entityCoordonate, gameM.getEntityTabSettings()[i])) {
                        if (!gameM.getEntityTab()[i].canMove(direction, i, gameM, gameM.getEntityTabSettings()[i])) {
                            collisionOn = true;
                        } else {
                            if(!gameM.updateBlock(direction, i)) {
                                collisionOn = true;
                            }
                            else {
                                avancer = true;
                            }
                        }
                    }
                }
                i++;
            }
        }

        return !collisionOn;
    }

    /**
     * Charge les images du joueur
     */
    @Override
    public void loadImage() {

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

    /**
     * Getter de l'image actuelle du joueur en fonction de sa direction et son numéro de sprite
     * @param direct String pour sélectionner une image en particulier (en fonction de la direction par exemple)
     * @return Renvoie l'image demandée
     */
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

    /**
     * Getter de l'image par défaut du joueur
     * @return Renvoie l'image par défaut du joueur
     */
    @Override
    public BufferedImage getImage() {
        return down1;
    }

}
