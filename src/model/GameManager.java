package model;

import model.entity.Block;
import model.entity.Entity;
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
    //private Player player = new Player();
    //private Block block = new Block();

    private int entityTabSettings[][];      // Liste des coordonnées et des vitesse des entités en jeu
    private Entity entityTab[];                // Listes des entitéss en jeu
    private int mapTileNum[][];             // Liste des cases lu dans le fichier txt du niveau
    private int entityMap[][];              // Liste des entités lu dans le fichier txt du niveau
    private int nbrEntity;                  // Nombre d'entité en jeu dans le niveau
    private int nbrBlock;
    private int nbrFinish;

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
        entityTabSettings = new int[nbrEntity][3];
        entityTab= new Entity[nbrEntity];


        for(int i = 0; i < nbrEntity; i++) {
            entityTabSettings[i][0] = entityMap[i][1] * tileSize;
            entityTabSettings[i][1] = entityMap[i][2] * tileSize;
            entityTabSettings[i][2] = entityMap[i][3];

            if(entityMap[i][0] == 0) {
                entityTab[i] = new Player();
                entityTab[i].setDefaultValues(20, 42, 20, 15);
            }
            else if(entityMap[i][0] == 1) {
                entityTab[i] = new Block();
                entityTab[i].setDefaultValues(1, 1, tileSize - 2, tileSize - 2);
                nbrBlock++;
            }
        }

        nbrFinish = 0;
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
                entityTab[0].setDirection("up");
            }
            else if(downPressed) {
                entityTab[0].setDirection("down");
            }
            else if(leftPressed) {
                entityTab[0].setDirection("left");
            }
            else if(rightPressed) {
                entityTab[0].setDirection("right");
            }

            //CHECK TILE COLLISION
            boolean collisionOn;
            collisionOn = cChecker.checkTile(entityTab[0], entityTabSettings[0], tileSize, tileM, mapTileNum);

            if(!collisionOn) {

                boolean avancer = false;
                int i = 1;
                int j = 1;

                switch(entityTab[0].getDirection()) {
                    case "up":

                        while(i < entityTabSettings.length && !collisionOn && !avancer) {

                            if(entityTab[i] instanceof Block) {

                                if(cChecker.checkEntityEntity(entityTab[0], entityTab[i], "up", entityTabSettings[0], entityTabSettings[i], tileSize)) {

                                    if(!cChecker.checkBlock(entityTab[i], entityTabSettings[i], tileSize, tileM, mapTileNum, "up")) {

                                        while (j < entityTabSettings.length && !collisionOn) {
                                            if(j != i) {
                                                if(cChecker.checkEntityEntity(entityTab[i], entityTab[j], "up", entityTabSettings[i], entityTabSettings[j], tileSize)) {
                                                    collisionOn = true;
                                                }
                                            }
                                            j++;
                                        }

                                        if(!collisionOn) {
                                            updateBlock("up", i);
                                            avancer = true;
                                        }
                                    }
                                    else {
                                        collisionOn = true;
                                    }
                                }
                            }
                            i++;
                        }
                        if (!collisionOn) {
                            entityTabSettings[0][1] -= entityTabSettings[0][2];
                        }
                        break;
                    case "down":

                        while(i < entityTabSettings.length && !collisionOn && !avancer) {
                            if(entityTab[i] instanceof Block) {

                                if(cChecker.checkEntityEntity(entityTab[0], entityTab[1], "down", entityTabSettings[0], entityTabSettings[i], tileSize)) {
                                    if(!cChecker.checkBlock(entityTab[i], entityTabSettings[i], tileSize, tileM, mapTileNum, "down")) {

                                        while (j < entityTabSettings.length && !collisionOn) {
                                            if(j != i) {
                                                
                                                if(cChecker.checkEntityEntity(entityTab[i], entityTab[j], "down", entityTabSettings[i], entityTabSettings[j], tileSize)) {

                                                    collisionOn = true;
                                                }
                                            }
                                            j++;
                                        }

                                        if(!collisionOn) {
                                            updateBlock("down", i);
                                            avancer = true;
                                        }
                                    }
                                    else {
                                        collisionOn = true;
                                    }
                                }
                            }
                            i++;
                        }
                        if (!collisionOn) {
                            entityTabSettings[0][1] += entityTabSettings[0][2];
                        }
                        break;
                    case "left":

                        while(i < entityTabSettings.length && !collisionOn && !avancer) {
                            if(entityTab[i] instanceof Block) {

                                if(cChecker.checkEntityEntity(entityTab[0], entityTab[1], "left", entityTabSettings[0], entityTabSettings[i], tileSize)) {
                                    if(!cChecker.checkBlock(entityTab[i], entityTabSettings[i], tileSize, tileM, mapTileNum, "left")) {

                                        while (j < entityTabSettings.length && !collisionOn) {
                                            if(j != i) {
                                                if(cChecker.checkEntityEntity(entityTab[i], entityTab[j], "left", entityTabSettings[i], entityTabSettings[j], tileSize)) {
                                                    collisionOn = true;
                                                }
                                            }
                                            j++;
                                        }

                                        if(!collisionOn) {
                                            updateBlock("left", i);
                                            avancer = true;
                                        }
                                    }
                                    else {
                                        collisionOn = true;
                                    }
                                }
                            }
                            i++;
                        }
                        if (!collisionOn) {
                            entityTabSettings[0][0] -= entityTabSettings[0][2];
                        }
                        break;
                    case "right":

                        while(i < entityTabSettings.length && !collisionOn && !avancer) {
                            if(entityTab[i] instanceof Block) {

                                if(cChecker.checkEntityEntity(entityTab[0], entityTab[i], "right", entityTabSettings[0], entityTabSettings[i], tileSize)) {
                                    if(!cChecker.checkBlock(entityTab[i], entityTabSettings[i], tileSize, tileM, mapTileNum, "right")) {

                                        while (j < entityTabSettings.length && !collisionOn) {
                                            if(j != i) {
                                                if(cChecker.checkEntityEntity(entityTab[i], entityTab[j], "right", entityTabSettings[i], entityTabSettings[j], tileSize)) {
                                                    collisionOn = true;
                                                }
                                            }
                                            j++;
                                        }

                                        if(!collisionOn) {
                                            updateBlock("right", i);
                                            avancer = true;
                                        }
                                    }
                                    else {
                                        collisionOn = true;
                                    }
                                }
                            }
                            i++;
                        }
                        if (!collisionOn) {
                            entityTabSettings[0][0]  += entityTabSettings[0][2];
                        }
                        break;
                }
            }


            entityTab[0].setSpriteCounter(entityTab[0].getSpriteCounter() + 1);
            if(entityTab[0].getSpriteCounter() > 12) {
                if(entityTab[0].getSpriteNum() != 4) {
                    entityTab[0].setSpriteNum(entityTab[0].getSpriteNum() + 1);
                }
                else {
                    entityTab[0].setSpriteNum(1);
                }
                entityTab[0].setSpriteCounter(0);
            }
        }
        else {
            entityTab[0].setDirection("static");
        }
    }

    public void updateBlock(String direction, int i) {
        int oldTileBlock;
        int tileBlock;
        switch (direction) {
            case "up":
                oldTileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (oldTileBlock == 9) {
                    nbrFinish--;
                }

                entityTabSettings[i][1] -= entityTabSettings[i][2];

                tileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (tileBlock == 9) {
                    nbrFinish++;
                }

                if(nbrFinish == nbrBlock) {
                    mapTileNum[col - 1][6] = 10;
                }
                else {
                    mapTileNum[col - 1][6] = 2;
                }
                break;
            case "down":
                oldTileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (oldTileBlock == 9) {
                    nbrFinish--;
                }

                entityTabSettings[i][1] += entityTabSettings[i][2];

                tileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (tileBlock == 9) {
                    nbrFinish++;
                }

                if(nbrFinish == nbrBlock) {
                    mapTileNum[col - 1][6] = 10;
                }
                else {
                    mapTileNum[col - 1][6] = 2;
                }
                break;
            case "left":
                oldTileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (oldTileBlock == 9) {
                    nbrFinish--;
                }

                entityTabSettings[i][0] -= entityTabSettings[i][2];

                tileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (tileBlock == 9) {
                    nbrFinish++;
                }

                if(nbrFinish == nbrBlock) {
                    mapTileNum[col - 1][6] = 10;
                }
                else {
                    mapTileNum[col - 1][6] = 2;
                }
                break;
            case "right":
                oldTileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (oldTileBlock == 9) {
                    nbrFinish--;
                }

                entityTabSettings[i][0] += entityTabSettings[i][2];

                tileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (tileBlock == 9) {
                    nbrFinish++;
                }

                if(nbrFinish == nbrBlock) {
                    mapTileNum[col - 1][6] = 10;
                }
                else {
                    mapTileNum[col - 1][6] = 2;
                }
                break;
        }
    }

    public int[][] getMapTileNum() {
        return mapTileNum;
    }

    public TileManager getTileM() {
        return tileM;
    }

    public Entity getPlayer() {
        return entityTab[0];
    }

    public Entity[] getBlock() {
        Entity blockTab[] = new Entity[nbrBlock];
        int j = 0;
        for(int i = 0; i < entityTab.length; i++) {
            if(entityTab[i] instanceof Block) {
                blockTab[j] = entityTab[i];
                j++;
            }
        }

        return blockTab;
    }

    public int[][] getBlockSettings() {
        int blockTab[][] = new int[nbrBlock][3];
        int j = 0;
        for(int i = 0; i < entityTabSettings.length; i++) {
            if(entityTab[i] instanceof Block) {
                blockTab[j] = entityTabSettings[i];
                j++;
            }
        }

        return blockTab;
    }

    public int[][] getEntityTab() {
        return entityTabSettings;
    }
}
