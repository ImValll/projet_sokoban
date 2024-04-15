package model;

import model.entity.Block;
import model.tiles.TileManager;
import model.entity.Entity;

public class CollisionChecker {

    /**
     * Constructeur du checker de collision
     */
    public CollisionChecker() {
    }

    public boolean checkTile(Entity entity, int entityCoordinate[], int tileSize, TileManager tileM, int mapTileNum[][]) {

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

    public Boolean checkBlock(Block block, int entityCoordinate[], int tileSize, TileManager tileM, int mapTileNum[][], String direction) {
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
