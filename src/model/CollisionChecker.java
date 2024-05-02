package model;

import model.entity.Block;
import model.entity.Player;
import model.tiles.TileManager;
import model.entity.Entity;

import java.util.Arrays;

public class CollisionChecker {

    /**
     * Constructeur du checker de collision
     */
    public CollisionChecker() {
    }

    /**
     * Vérifie si une entité fonce dans un mur
     * @param entity L'entité en question
     * @param entityCoordinate Les coordonées de l'entité
     * @param tileSize La tailles des tiles en jeu
     * @param tileM Le TileManager
     * @param mapTileNum Le tableau des tiles en jeu
     * @return Renvoie si une colision se produit ou non si l'entité avance
     */
    public boolean checkEntityTile(Entity entity, int entityCoordinate[], int tileSize, TileManager tileM, int mapTileNum[][]) {

        int entityLeftWorldX = entityCoordinate[0] + entity.getSolidArea().x;
        int entityRightWorldX = entityCoordinate[0] + entity.getSolidArea().x + entity.getSolidArea().width;
        int entityTopWorldY = entityCoordinate[1] + entity.getSolidArea().y;
        int entityBottomWorldY = entityCoordinate[1] + entity.getSolidArea().y + entity.getSolidArea().height;

        int entityLeftCol = entityLeftWorldX/tileSize;
        int entityRightCol = entityRightWorldX/tileSize;
        int entityTopRow = entityTopWorldY/tileSize;
        int entityBottomRow = entityBottomWorldY/tileSize;

        int tileNum1, tileNum2;

        boolean collison = false;

        switch(entity.getDirection()) {
            case "up":
                entityTopRow = (entityTopWorldY - entityCoordinate[2])/tileSize;
                tileNum1 = mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = mapTileNum[entityRightCol][entityTopRow];
                if(tileM.tile[tileNum1].isCollision() == true || tileM.tile[tileNum2].isCollision() == true) {
                    collison = true;
                }
                break;
            case "down":
                entityBottomRow = (entityBottomWorldY + entityCoordinate[2])/tileSize;
                tileNum1 = mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2 = mapTileNum[entityRightCol][entityBottomRow];
                if(tileM.tile[tileNum1].isCollision() == true || tileM.tile[tileNum2].isCollision() == true) {
                    collison = true;
                }
                break;
            case "left":
                entityLeftCol = (entityLeftWorldX - entityCoordinate[2])/tileSize;
                tileNum1 = mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = mapTileNum[entityLeftCol][entityBottomRow];
                if(tileM.tile[tileNum1].isCollision() == true || tileM.tile[tileNum2].isCollision() == true) {
                    collison = true;
                }
                break;
            case "right":
                entityRightCol = (entityRightWorldX + entityCoordinate[2])/tileSize;
                tileNum1 = mapTileNum[entityRightCol][entityTopRow];
                tileNum2 = mapTileNum[entityRightCol][entityBottomRow];
                if(tileM.tile[tileNum1].isCollision() == true || tileM.tile[tileNum2].isCollision() == true) {
                    collison = true;
                }
                break;
        }

        return collison;
    }

    /**
     * Vérifie si l'entité passe dans la porte de sortie de niveau ouverte (la direction en forcément droite car l'entité
     * ne peux entrer dans la porte que par la droite
     * @param entity L'entité en question
     * @param entityCoordinate Les coordonées de l'entité
     * @param tileSize La tailles des tiles en jeu
     * @param tileM Le TileManager
     * @param mapTileNum Le tableau des tiles en jeu
     * @return Renvoie si l'entité est dans la porte de sortie ouverte ou non
     */
    public boolean checkEntityFinishTile(Entity entity, int entityCoordinate[], int tileSize, TileManager tileM, int mapTileNum[][]) {

        int entityLeftWorldX = entityCoordinate[0] + entity.getSolidArea().x;
        int entityRightWorldX = entityCoordinate[0] + entity.getSolidArea().x + entity.getSolidArea().width;
        int entityTopWorldY = entityCoordinate[1] + entity.getSolidArea().y;
        int entityBottomWorldY = entityCoordinate[1] + entity.getSolidArea().y + entity.getSolidArea().height;

        int entityLeftCol = entityLeftWorldX/tileSize;
        int entityRightCol = entityRightWorldX/tileSize;
        int entityTopRow = entityTopWorldY/tileSize;
        int entityBottomRow = entityBottomWorldY/tileSize;

        int tileNum1, tileNum2;

        boolean exit = false;

        entityRightCol = (entityRightWorldX + entityCoordinate[2])/tileSize;
        tileNum1 = mapTileNum[entityRightCol][entityTopRow];
        tileNum2 = mapTileNum[entityRightCol][entityBottomRow];
        if(tileM.tile[tileNum1].isExit() == true || tileM.tile[tileNum2].isExit() == true) {
            exit = true;
        }

        return exit;
    }

    /**
     * Vérifie si l'entité entre dans une case spéciale en avançant
     * @param entity L'entité en question
     * @param entityCoordinate Les coordonées de l'entité
     * @param tileSize La tailles des cases en jeu
     * @param mapTileNum Le tableau des tiles en jeu
     * @param direction La direction de l'entité
     * @return Renvoie si l'entité entre en collision avec une case spéciale ou non
     */
    public int[] checkEntitySpecialTile(Entity entity, int entityCoordinate[], int tileSize, int mapTileNum[][], String direction) {

        int entityLeftWorldX = entityCoordinate[0] + entity.getSolidArea().x;
        int entityRightWorldX = entityCoordinate[0] + entity.getSolidArea().x + entity.getSolidArea().width;
        int entityTopWorldY = entityCoordinate[1] + entity.getSolidArea().y;
        int entityBottomWorldY = entityCoordinate[1] + entity.getSolidArea().y + entity.getSolidArea().height;

        int entityLeftCol = entityLeftWorldX/tileSize;
        int entityRightCol = entityRightWorldX/tileSize;
        int entityTopRow = entityTopWorldY/tileSize;
        int entityBottomRow = entityBottomWorldY/tileSize;

        int tileNum1, tileNum2;

        int coordonatesTile[] = new int[]{-1, -1};

        switch(direction) {
            case "up":
                entityTopRow = (entityTopWorldY - entityCoordinate[2])/tileSize;
                tileNum1 = mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = mapTileNum[entityRightCol][entityTopRow];
                if(tileNum1 >= 13) {
                    coordonatesTile[0] = entityLeftCol;
                    coordonatesTile[1] = entityTopRow;
                }
                else if(tileNum2 >= 13) {
                    coordonatesTile[0] = entityRightCol;
                    coordonatesTile[1] = entityTopRow;
                }
                break;
            case "down":
                entityBottomRow = (entityBottomWorldY + entityCoordinate[2])/tileSize;
                tileNum1 = mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2 = mapTileNum[entityRightCol][entityBottomRow];
                if(tileNum1 >= 13) {
                    coordonatesTile[0] = entityLeftCol;
                    coordonatesTile[1] = entityBottomRow;
                }
                else if(tileNum2 >= 13) {
                    coordonatesTile[0] = entityRightCol;
                    coordonatesTile[1] = entityBottomRow;
                }
                break;
            case "left":
                entityLeftCol = (entityLeftWorldX - entityCoordinate[2])/tileSize;
                tileNum1 = mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = mapTileNum[entityLeftCol][entityBottomRow];
                if(tileNum1 >= 13) {
                    coordonatesTile[0] = entityLeftCol;
                    coordonatesTile[1] = entityTopRow;
                }
                else if(tileNum2 >= 13) {
                    coordonatesTile[0] = entityLeftCol;
                    coordonatesTile[1] = entityBottomRow;
                }
                break;
            case "right":
                entityRightCol = (entityRightWorldX + entityCoordinate[2])/tileSize;
                tileNum1 = mapTileNum[entityRightCol][entityTopRow];
                tileNum2 = mapTileNum[entityRightCol][entityBottomRow];
                if(tileNum1 >= 13) {
                    coordonatesTile[0] = entityRightCol;
                    coordonatesTile[1] = entityTopRow;
                }
                else if(tileNum2 >= 13) {
                    coordonatesTile[0] = entityRightCol;
                    coordonatesTile[1] = entityBottomRow;
                }
                break;
        }

        return coordonatesTile;
    }

    /**
     * Vérifie si deux entités entrent en collision
     * @param entity1 La première entité (celle qui bouge)
     * @param entity2 La deuxième entité (la "statique"
     * @param direction La direction de la première entité
     * @param entity1Coordinate Les coordonées de la première entité
     * @param entity2Coordinate Les coordonées de la deuxième entité
     * @param tileSize La tailles des cases en jeu
     * @return Renvoie s'il y a ou non collision entre les deux entités
     */
    public boolean checkEntityEntity(Entity entity1, Entity entity2, String direction, int entity1Coordinate[], int entity2Coordinate[], int tileSize) {

        boolean collision = false;

        int entity1LeftWorldX = (entity1Coordinate[0] + entity1.getSolidArea().x);
        int entity1RightWorldX = (entity1Coordinate[0] + entity1.getSolidArea().x + entity1.getSolidArea().width);
        int entity1TopWorldY = (entity1Coordinate[1] + entity1.getSolidArea().y);
        int entity1BottomWorldY = (entity1Coordinate[1] + entity1.getSolidArea().y + entity1.getSolidArea().height);


        int entity2LeftWorldX;
        int entity2RightWorldX;
        int entity2TopWorldY;
        int entity2BottomWorldY;

        if(entity2 instanceof Block) {
            entity2LeftWorldX = (entity2Coordinate[0] + entity2.getSolidArea().x - 1);
            entity2RightWorldX = (entity2Coordinate[0] + entity2.getSolidArea().x - 1 + entity2.getSolidArea().width + 2);
            entity2TopWorldY = (entity2Coordinate[1] + entity2.getSolidArea().y - 1);
            entity2BottomWorldY = (entity2Coordinate[1] + entity2.getSolidArea().y - 1 + entity2.getSolidArea().height + 2);
        }
        else {
            entity2LeftWorldX = (entity2Coordinate[0] + entity2.getSolidArea().x);
            entity2RightWorldX = (entity2Coordinate[0] + entity2.getSolidArea().x + entity2.getSolidArea().width);
            entity2TopWorldY = (entity2Coordinate[1] + entity2.getSolidArea().y);
            entity2BottomWorldY = (entity2Coordinate[1] + entity2.getSolidArea().y + entity2.getSolidArea().height);
        }

        switch (direction) {
            case "up":

                if ((entity1TopWorldY - entity1Coordinate[2] > entity2TopWorldY &&
                        entity1TopWorldY - entity1Coordinate[2] < entity2BottomWorldY &&
                        entity1LeftWorldX > entity2LeftWorldX &&
                        entity1LeftWorldX < entity2RightWorldX) ||
                        (entity1TopWorldY - entity1Coordinate[2] > entity2TopWorldY &&
                                entity1TopWorldY - entity1Coordinate[2] < entity2BottomWorldY &&
                                entity1RightWorldX > entity2LeftWorldX &&
                                entity1RightWorldX < entity2RightWorldX)) {
                    collision = true;
                }

                break;
            case "down":

                if ((entity1BottomWorldY + entity1Coordinate[2] > entity2TopWorldY &&
                        entity1BottomWorldY + entity1Coordinate[2] < entity2BottomWorldY &&
                        entity1LeftWorldX > entity2LeftWorldX &&
                        entity1LeftWorldX < entity2RightWorldX) ||
                        (entity1BottomWorldY + entity1Coordinate[2] > entity2TopWorldY &&
                                entity1BottomWorldY + entity1Coordinate[2] < entity2BottomWorldY &&
                                entity1RightWorldX > entity2LeftWorldX &&
                                entity1RightWorldX < entity2RightWorldX)) {
                    collision = true;
                }

                break;
            case "left":

                if ((entity1TopWorldY > entity2TopWorldY &&
                        entity1TopWorldY < entity2BottomWorldY &&
                        entity1LeftWorldX - entity1Coordinate[2] > entity2LeftWorldX &&
                        entity1LeftWorldX - entity1Coordinate[2] < entity2RightWorldX) ||
                        (entity1BottomWorldY > entity2TopWorldY &&
                                entity1BottomWorldY < entity2BottomWorldY &&
                                entity1LeftWorldX - entity1Coordinate[2] > entity2LeftWorldX &&
                                entity1LeftWorldX - entity1Coordinate[2] < entity2RightWorldX)) {
                    collision = true;
                }

                break;
            case "right":

                if ((entity1TopWorldY > entity2TopWorldY &&
                        entity1TopWorldY < entity2BottomWorldY &&
                        entity1RightWorldX + entity1Coordinate[2] > entity2LeftWorldX &&
                        entity1RightWorldX + entity1Coordinate[2] < entity2RightWorldX) ||
                        (entity1BottomWorldY > entity2TopWorldY &&
                                entity1BottomWorldY < entity2BottomWorldY &&
                                entity1RightWorldX + entity1Coordinate[2] > entity2LeftWorldX &&
                                entity1RightWorldX + entity1Coordinate[2] < entity2RightWorldX)) {
                    collision = true;
                }

                break;
        }

        return collision;
    }

    /**
     * Vérifie si le block entre en collision avec un mur s'il bouge
     * @param block Le block en question
     * @param entityCoordinate Les coordonées du block
     * @param tileSize La taille des cases en jeu
     * @param tileM Le TileManager
     * @param mapTileNum Le tableau des tiles en jeu
     * @param direction La direction du block
     * @return Renvoie si le block entre en collision avec un mur s'il est poussé
     */
    public boolean checkBlock(Entity block, int entityCoordinate[], int tileSize, TileManager tileM, int mapTileNum[][], String direction) {
        int entityLeftWorldX = entityCoordinate[0] + block.getSolidArea().x;
        int entityRightWorldX = entityCoordinate[0] + block.getSolidArea().x + block.getSolidArea().width;
        int entityTopWorldY = entityCoordinate[1] + block.getSolidArea().y;
        int entityBottomWorldY = entityCoordinate[1] + block.getSolidArea().y + block.getSolidArea().height;

        int entityLeftCol = entityLeftWorldX/tileSize;
        int entityRightCol = entityRightWorldX/tileSize;
        int entityTopRow = entityTopWorldY/tileSize;
        int entityBottomRow = entityBottomWorldY/tileSize;

        int tileNum1, tileNum2;

        boolean collison = false;

        switch(direction) {
            case "up":
                entityTopRow = (entityTopWorldY - entityCoordinate[2])/tileSize;
                tileNum1 = mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = mapTileNum[entityRightCol][entityTopRow];
                if(tileM.tile[tileNum1].isCollision() == true || tileM.tile[tileNum2].isCollision() == true) {
                    collison = true;
                }
                break;
            case "down":
                entityBottomRow = (entityBottomWorldY + entityCoordinate[2])/tileSize;
                tileNum1 = mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2 = mapTileNum[entityRightCol][entityBottomRow];
                if(tileM.tile[tileNum1].isCollision() == true || tileM.tile[tileNum2].isCollision() == true) {
                    collison = true;
                }
                break;
            case "left":
                entityLeftCol = (entityLeftWorldX - entityCoordinate[2])/tileSize;
                tileNum1 = mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = mapTileNum[entityLeftCol][entityBottomRow];
                if(tileM.tile[tileNum1].isCollision() == true || tileM.tile[tileNum2].isCollision() == true) {
                    collison = true;
                }
                break;
            case "right":
                entityRightCol = (entityRightWorldX + entityCoordinate[2])/tileSize;
                tileNum1 = mapTileNum[entityRightCol][entityTopRow];
                tileNum2 = mapTileNum[entityRightCol][entityBottomRow];
                if(tileM.tile[tileNum1].isCollision() == true || tileM.tile[tileNum2].isCollision() == true) {
                    collison = true;
                }
                break;
        }

        return collison;
    }
}
