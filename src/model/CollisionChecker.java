package model;

import model.tiles.TileManager;
import model.entity.Entity;

public class CollisionChecker {

    public CollisionChecker() {
    }

    public boolean checkTile(Entity entity, int x, int y, int tileSize, TileManager tileM, int mapTileNum[][]) {

        int entityLeftWorldX = x + entity.getSolidArea().x;
        int entityRightWorldX = x + entity.getSolidArea().x + entity.getSolidArea().width;
        int entityTopWorldY = y + entity.getSolidArea().y;
        int entityBottomWorldY = y + entity.getSolidArea().y + entity.getSolidArea().height;

        int entityLeftCol = entityLeftWorldX/tileSize;
        int entityRightCol = entityRightWorldX/tileSize;
        int entityTopRow = entityTopWorldY/tileSize;
        int entityBottomRow = entityBottomWorldY/tileSize;

        int tileNum1, tileNum2;

        boolean collison = false;

        switch(entity.getDirection()) {
            case "up":
                entityTopRow = (entityTopWorldY - entity.getSpeed())/tileSize;
                tileNum1 = mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = mapTileNum[entityRightCol][entityTopRow];
                if(tileM.tile[tileNum1].isCollision() == true || tileM.tile[tileNum2].isCollision() == true) {
                    collison = true;
                }
                break;
            case "down":
                entityBottomRow = (entityBottomWorldY + entity.getSpeed())/tileSize;
                tileNum1 = mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2 = mapTileNum[entityRightCol][entityBottomRow];
                if(tileM.tile[tileNum1].isCollision() == true || tileM.tile[tileNum2].isCollision() == true) {
                    collison = true;
                }
                break;
            case "left":
                entityLeftCol = (entityLeftWorldX - entity.getSpeed())/tileSize;
                tileNum1 = mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = mapTileNum[entityLeftCol][entityBottomRow];
                if(tileM.tile[tileNum1].isCollision() == true || tileM.tile[tileNum2].isCollision() == true) {
                    collison = true;
                }
                break;
            case "right":
                entityRightCol = (entityRightWorldX + entity.getSpeed())/tileSize;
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
