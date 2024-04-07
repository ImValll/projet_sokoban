package Main;

import entity.Entity;

public class CollisionChecker {
    private GamePanel gp;

    public CollisionChecker(GamePanel gp) {
        this.gp = gp;
    }

    public void checkTile(Entity entity) {

        int entityLeftWorldX = entity.getX() + entity.getSolidArea().x;
        int entityRightWorldX = entity.getX() + entity.getSolidArea().x + entity.getSolidArea().width;
        int entityTopWorldY = entity.getY() + entity.getSolidArea().y;
        int entityBottomWorldY = entity.getY() + entity.getSolidArea().y + entity.getSolidArea().height;

        int entityLeftCol = entityLeftWorldX/gp.getTileSize();
        int entityRightCol = entityRightWorldX/gp.getTileSize();
        int entityTopRow = entityTopWorldY/gp.getTileSize();
        int entityBottomRow = entityBottomWorldY/gp.getTileSize();

        int tileNum1, tileNum2;

        switch(entity.getDirection()) {
            case "up":
                entityTopRow = (entityTopWorldY - entity.getSpeed())/gp.getTileSize();
                tileNum1 = gp.getTileM().mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.getTileM().mapTileNum[entityRightCol][entityTopRow];
                if(gp.getTileM().tile[tileNum1].isCollision() == true || gp.getTileM().tile[tileNum2].isCollision() == true) {
                    entity.setCollisionOn(true);
                }
                break;
            case "down":
                entityBottomRow = (entityBottomWorldY + entity.getSpeed())/gp.getTileSize();
                tileNum1 = gp.getTileM().mapTileNum[entityLeftCol][entityBottomRow];
                tileNum2 = gp.getTileM().mapTileNum[entityRightCol][entityBottomRow];
                if(gp.getTileM().tile[tileNum1].isCollision() == true || gp.getTileM().tile[tileNum2].isCollision() == true) {
                    entity.setCollisionOn(true);
                }
                break;
            case "left":
                entityLeftCol = (entityLeftWorldX - entity.getSpeed())/gp.getTileSize();
                tileNum1 = gp.getTileM().mapTileNum[entityLeftCol][entityTopRow];
                tileNum2 = gp.getTileM().mapTileNum[entityLeftCol][entityBottomRow];
                if(gp.getTileM().tile[tileNum1].isCollision() == true || gp.getTileM().tile[tileNum2].isCollision() == true) {
                    entity.setCollisionOn(true);
                }
                break;
            case "right":
                entityRightCol = (entityRightWorldX + entity.getSpeed())/gp.getTileSize();
                tileNum1 = gp.getTileM().mapTileNum[entityRightCol][entityTopRow];
                tileNum2 = gp.getTileM().mapTileNum[entityRightCol][entityBottomRow];
                if(gp.getTileM().tile[tileNum1].isCollision() == true || gp.getTileM().tile[tileNum2].isCollision() == true) {
                    entity.setCollisionOn(true);
                }
                break;
        }
    }
}
