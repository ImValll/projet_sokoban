package model;

import model.entity.Block;
import model.entity.Player;
import model.tiles.TileManager;
import view.GamePanel;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class GameManager {

    private int tileSize;
    private int row;
    private int col;

    private TileManager tileM = new TileManager();
    private CollisionChecker cChecker = new CollisionChecker();
    private Player player = new Player();
    private Block block = new Block();

    private int entityTab[][];      // Liste des entités en jeu avec leur coordonnées et leur vitesse
    private int mapTileNum[][];     // Liste des cases lu dans le fichier txt du niveau
    private int entityMap[][];      // Liste des entités lu dans le fichier txt du niveau
    private int nbrEntity;          // Nombre d'entité en jeu dans le niveau

    private int numLevel;           // Numéro du niveau

    public GameManager(int tileSize, int row, int col) {
        this.tileSize = tileSize;
        this.row = row;
        this.col = col;
        this.numLevel = 0;
        setSettings();
    }

    /**
     * Initialise les paramètres du niveau (place les tiles et les entités du niveau
     */
    public void setSettings() {
        if(numLevel == 0) {
            entityMap = getSettings("/maps/level01Entity.txt");
            mapTileNum = tileM.loadMap("/maps/level01.txt", col, row);
        }
        entityTab = new int[nbrEntity][3];


        for(int i = 0; i < nbrEntity; i++) {
            entityTab[i][0] = entityMap[i][1] * tileSize;
            entityTab[i][1] = entityMap[i][2] * tileSize;
            entityTab[i][2] = entityMap[i][3];
        }
        player.setDefaultValues(20, 42, 20, 15);
        block.setDefaultValues(1, 1, tileSize - 2, tileSize - 2);
    }

    /**
     * Récupère le design de la map du niveau dans le txt correspondant
     * @param filePath Chemin du txt du niveau choisis
     * @return Renvoie la map du niveau dans un tableau à double entrée (si une erreur se produit, renvoie un tableau de taille [0][0]
     */
    public int[][] getSettings(String filePath) {
        try {
            InputStream is = getClass().getResourceAsStream(filePath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int nbrLine = 0;
            String line;
            br.mark(8192);
            while((line = br.readLine()) != null)
            {
                nbrLine++;
            }
            br.reset();

            int entityMap[][] = new int[nbrLine][4];

            for(int i = 0; i < nbrLine; i++) {
                line = br.readLine();

                String items[] = line.split(" ");

                entityMap[i][0] = Integer.parseInt(items[0]);
                entityMap[i][1] = Integer.parseInt(items[1]);
                entityMap[i][2] = Integer.parseInt(items[2]);
                if(items.length == 4) {
                    entityMap[i][3] = Integer.parseInt(items[3]);
                }
                else {
                    entityMap[i][3] = tileSize;
                }
            }
            br.close();
            nbrEntity = entityMap.length;
            return entityMap;
        }catch(Exception e) {
            int entityMap[][] = new int[0][0];
            return entityMap;
        }
    }

    /**
     * Fonction qui update les coordonnées des entités
     */
    public void update(boolean upPressed, boolean downPressed, boolean leftPressed, boolean rightPressed) {
        updatePlayer(upPressed, downPressed, leftPressed, rightPressed);
    }

    /**
     * Met à jour les coordonnées du joueur
     */
    public void updatePlayer(boolean upPressed, boolean downPressed, boolean leftPressed, boolean rightPressed) {

        if(upPressed || downPressed || leftPressed || rightPressed) {

            if(upPressed) {
                player.setDirection("up");
            }
            else if(downPressed) {
                player.setDirection("down");
            }
            else if(leftPressed) {
                player.setDirection("left");
            }
            else if(rightPressed) {
                player.setDirection("right");
            }

            //CHECK TILE COLLISION
            boolean collisionOn;
            collisionOn = cChecker.checkTile(player, entityTab[0], tileSize, tileM, mapTileNum);

            if(collisionOn == false) {
                int playerLeftWorldX = (entityTab[0][0] + player.getSolidArea().x);
                int playerRightWorldX = (entityTab[0][0] + player.getSolidArea().x + player.getSolidArea().width);
                int playerTopWorldY = (entityTab[0][1] + player.getSolidArea().y);
                int playerBottomWorldY = (entityTab[0][1] + player.getSolidArea().y + player.getSolidArea().height);

                switch(player.getDirection()) {
                    case "up":

                        if((playerTopWorldY - entityTab[0][2] > entityTab[1][1] &&
                                playerTopWorldY - entityTab[0][2] < entityTab[1][1] + tileSize &&
                                playerLeftWorldX > entityTab[1][0] &&
                                playerLeftWorldX < entityTab[1][0] + tileSize) ||
                                (playerTopWorldY - entityTab[0][2] > entityTab[1][1] &&
                                        playerTopWorldY - entityTab[0][2] < entityTab[1][1] + tileSize &&
                                        playerRightWorldX > entityTab[1][0] &&
                                        playerRightWorldX < entityTab[1][0] + tileSize)) {
                            if(!cChecker.checkBlock(block, entityTab[1], tileSize, tileM, mapTileNum, player.getDirection())) {
                                entityTab[0][1] -= entityTab[0][2];
                                entityTab[1][1] -= entityTab[1][2];
                            }
                        }
                        else {
                            entityTab[0][1] -= entityTab[0][2];
                        }
                        break;
                    case "down":

                        if((playerBottomWorldY + entityTab[0][2] > entityTab[1][1] &&
                                playerBottomWorldY + entityTab[0][2] < entityTab[1][1] + tileSize &&
                                playerLeftWorldX > entityTab[1][0] &&
                                playerLeftWorldX < entityTab[1][0] + tileSize) ||
                                (playerBottomWorldY + entityTab[0][2] > entityTab[1][1] &&
                                        playerBottomWorldY + entityTab[0][2] < entityTab[1][1] + tileSize &&
                                        playerRightWorldX > entityTab[1][0] &&
                                        playerRightWorldX < entityTab[1][0] + tileSize)) {
                            if(!cChecker.checkBlock(block, entityTab[1], tileSize, tileM, mapTileNum, player.getDirection())) {
                                entityTab[0][1] += entityTab[0][2];
                                entityTab[1][1] += entityTab[1][2];
                            }
                        }
                        else {
                            entityTab[0][1] += entityTab[0][2];
                        }

                        break;
                    case "left":

                        if((playerTopWorldY > entityTab[1][1] &&
                                playerTopWorldY < entityTab[1][1] + tileSize &&
                                playerLeftWorldX - entityTab[0][2] > entityTab[1][0] &&
                                playerLeftWorldX - entityTab[0][2] < entityTab[1][0] + tileSize) ||
                                (playerBottomWorldY > entityTab[1][1] &&
                                        playerBottomWorldY < entityTab[1][1] + tileSize &&
                                        playerLeftWorldX - entityTab[0][2] > entityTab[1][0] &&
                                        playerLeftWorldX - entityTab[0][2] < entityTab[1][0] + tileSize)) {
                            if(!cChecker.checkBlock(block, entityTab[1], tileSize, tileM, mapTileNum, player.getDirection())) {
                                entityTab[0][0] -= entityTab[0][2];
                                entityTab[1][0] -= entityTab[1][2];
                            }
                        }
                        else {
                            entityTab[0][0] -= entityTab[0][2];
                        }

                        break;
                    case "right":

                        if((playerTopWorldY > entityTab[1][1] &&
                                playerTopWorldY < entityTab[1][1] + tileSize &&
                                playerRightWorldX + entityTab[0][2] > entityTab[1][0] &&
                                playerRightWorldX + entityTab[0][2] < entityTab[1][0] + tileSize) ||
                                (playerBottomWorldY > entityTab[1][1] &&
                                        playerBottomWorldY < entityTab[1][1] + tileSize &&
                                        playerRightWorldX + entityTab[0][2] > entityTab[1][0] &&
                                        playerRightWorldX + entityTab[0][2] < entityTab[1][0] + tileSize)) {
                            if(!cChecker.checkBlock(block, entityTab[1], tileSize, tileM, mapTileNum, player.getDirection())) {
                                entityTab[0][0]  += entityTab[0][2];
                                entityTab[1][0] += entityTab[1][2];
                            }
                        }
                        else {
                            entityTab[0][0]  += entityTab[0][2];
                        }

                        break;
                }
            }


            player.setSpriteCounter(player.getSpriteCounter() + 1);
            if(player.getSpriteCounter() > 12) {
                if(player.getSpriteNum() != 4) {
                    player.setSpriteNum(player.getSpriteNum() + 1);
                }
                else {
                    player.setSpriteNum(1);
                }
                player.setSpriteCounter(0);
            }
        }
        else {
            player.setDirection("static");
        }
    }

    public int[][] getMapTileNum() {
        return mapTileNum;
    }

    public TileManager getTileM() {
        return tileM;
    }

    public Player getPlayer() {
        return player;
    }

    public Block getBlock() {
        return block;
    }

    public int[][] getEntityTab() {
        return entityTab;
    }
}
