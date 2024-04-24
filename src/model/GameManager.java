package model;

import model.entity.Block;
import model.entity.Entity;
import model.entity.Player;
import model.tiles.PortalTiles;
import model.tiles.SpecialTiles;
import model.tiles.TileManager;
import view.GamePanel;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;

public class GameManager {

    private int tileSize;
    private int row;
    private int col;

    private TileManager tileM = new TileManager();
    private CollisionChecker cChecker = new CollisionChecker();
	private FileReader fReader = new FileReader();

	private int mapTileNum[][];             // Liste des cases lu dans le fichier txt du niveau
    private int nbrBlock;
    private int nbrFinish;

    private int entityMap[][];              // Liste des entités lu dans le fichier txt du niveau
    private int entityTabSettings[][];      // Liste des coordonnées et des vitesse des entités en jeu
    private Entity entityTab[];             // Listes des entitéss en jeu
    private int nbrEntity;                  // Nombre d'entité en jeu dans le niveau

	private int specialTilesTabCoordonate[][];	// Liste des coordonnées des cases spéciales en jeu
    private SpecialTiles specialTilesTab[];	// Liste des cases spéciales en jeu
    private int specialTilesMap[][];              // Liste des cases spéciales lu dans le fichier txt du niveau
    private int nbrSpecialTiles;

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
        nbrBlock = 0;
        if(numLevel == 0) {
            entityMap = fReader.getSettingsEntity("/maps/level01Entity.txt", tileSize, this);
            mapTileNum = fReader.loadMap("/maps/level01.txt", col, row);
            specialTilesMap = fReader.getSpecialTiles("/maps/level01SpecialTiles.txt", this);
        }
        else {
            entityMap = fReader.getSettingsEntity("/maps/endLevelEntity.txt", tileSize, this);
            mapTileNum = fReader.loadMap("/maps/endLevel.txt", col, row);
            specialTilesMap = fReader.getSpecialTiles("/maps/endLevelSpecialTiles.txt", this);
        }
        entityTabSettings = new int[nbrEntity][3];
        entityTab = new Entity[nbrEntity];
        specialTilesTabCoordonate = new int[nbrSpecialTiles][2];
        specialTilesTab = new SpecialTiles[nbrSpecialTiles];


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

        int j = 0;
        for (int i = 0; i < specialTilesMap.length; i++) {
            specialTilesTabCoordonate[j][0] = specialTilesMap[i][1];
            specialTilesTabCoordonate[j][1] = specialTilesMap[i][2];
            if (specialTilesMap[i][0] == 0) {
                mapTileNum[specialTilesMap[i][1]][specialTilesMap[i][2]] = 13;
                specialTilesTab[j] = new PortalTiles(j);
            }
            j++;
            if(entityMap[i][3] != -1) {
                specialTilesTabCoordonate[j][0] = specialTilesMap[i][4];
                specialTilesTabCoordonate[j][1] = specialTilesMap[i][5];
                if (specialTilesMap[i][3] == 0) {
                    mapTileNum[specialTilesMap[i][4]][specialTilesMap[i][5]] = 13;
                    specialTilesTab[j] = new PortalTiles(j);
                }
                specialTilesTab[j - 1].setTwinTile(specialTilesTab[j]);
                specialTilesTab[j].setTwinTile(specialTilesTab[j - 1]);

                j++;
            }
        }

        nbrFinish = 0;
    }

    public void nextLevel() {
        numLevel++;
        setSettings();
    }

    /**
     * Fonction qui update les coordonnées des entités
     */
    public void update(String direction) {
        updatePlayer(direction);
    }

    /**
     * Met à jour les coordonnées du joueur
     */
    public void updatePlayer(String direction) {

        if(true) {

            entityTab[0].setDirection(direction);

            //CHECK TILE COLLISION
            boolean collisionOn;
            collisionOn = cChecker.checkEntityTile(entityTab[0], entityTabSettings[0], tileSize, tileM, mapTileNum);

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
                            int coordonatesSpecialTiles[] = cChecker.checkEntitySpecialTile(entityTab[0], entityTabSettings[0], tileSize, mapTileNum, "up");
                            if (coordonatesSpecialTiles[0] == -1) {
                                entityTabSettings[0][1] -= entityTabSettings[0][2];
                            }
                            else {
                                int k = 0;
                                boolean find = false;
                                int indexSpecialTile = 0;
                                while (find == false) {
                                    if(specialTilesTabCoordonate[k][0] == coordonatesSpecialTiles[0] && specialTilesTabCoordonate[k][1] == coordonatesSpecialTiles[1]) {
                                        find = true;
                                        indexSpecialTile = k;
                                    }
                                    k++;
                                }
                                SpecialTiles tileSpecial = specialTilesTab[indexSpecialTile];
                                tileSpecial.actionTile(this, 0, "up");
                            }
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
                            int coordonatesSpecialTiles[] = cChecker.checkEntitySpecialTile(entityTab[0], entityTabSettings[0], tileSize, mapTileNum, "down");
                            if (coordonatesSpecialTiles[0] == -1) {
                                entityTabSettings[0][1] += entityTabSettings[0][2];
                            }
                            else {
                                int k = 0;
                                boolean find = false;
                                int indexSpecialTile = 0;
                                while (find == false) {
                                    if(specialTilesTabCoordonate[k][0] == coordonatesSpecialTiles[0] && specialTilesTabCoordonate[k][1] == coordonatesSpecialTiles[1]) {
                                        find = true;
                                        indexSpecialTile = k;
                                    }
                                    k++;
                                }
                                SpecialTiles tileSpecial = specialTilesTab[indexSpecialTile];
                                tileSpecial.actionTile(this, 0, "down");
                            }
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
                            int coordonatesSpecialTiles[] = cChecker.checkEntitySpecialTile(entityTab[0], entityTabSettings[0], tileSize, mapTileNum, "left");
                            if (coordonatesSpecialTiles[0] == -1) {
                                entityTabSettings[0][0] -= entityTabSettings[0][2];
                            }
                            else {
                                int k = 0;
                                boolean find = false;
                                int indexSpecialTile = 0;
                                while (find == false) {
                                    if(specialTilesTabCoordonate[k][0] == coordonatesSpecialTiles[0] && specialTilesTabCoordonate[k][1] == coordonatesSpecialTiles[1]) {
                                        find = true;
                                        indexSpecialTile = k;
                                    }
                                    k++;
                                }
                                SpecialTiles tileSpecial = specialTilesTab[indexSpecialTile];
                                tileSpecial.actionTile(this, 0, "left");
                            }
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
                            int coordonatesSpecialTiles[] = cChecker.checkEntitySpecialTile(entityTab[0], entityTabSettings[0], tileSize, mapTileNum, "right");
                            if (coordonatesSpecialTiles[0] == -1) {
                                if (cChecker.checkEntityFinishTile(entityTab[0], entityTabSettings[0], tileSize, tileM, mapTileNum)) {
                                    nextLevel();
                                }
                                else {
                                    entityTabSettings[0][0]  += entityTabSettings[0][2];
                                }
                            }
                            else {
                                int k = 0;
                                boolean find = false;
                                int indexSpecialTile = 0;
                                while (find == false) {
                                    if(specialTilesTabCoordonate[k][0] == coordonatesSpecialTiles[0] && specialTilesTabCoordonate[k][1] == coordonatesSpecialTiles[1]) {
                                        find = true;
                                        indexSpecialTile = k;
                                    }
                                    k++;
                                }
                                SpecialTiles tileSpecial = specialTilesTab[indexSpecialTile];
                                tileSpecial.actionTile(this, 0, "right");
                            }
                        }
                        break;
                }
            }


            entityTab[0].setSpriteCounter(entityTab[0].getSpriteCounter() + 1);
            if(entityTab[0].getSpriteCounter() > 8) {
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
        int[] coordonatesSpecialTiles;
        switch (direction) {
            case "up":
                oldTileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (oldTileBlock == 9) {
                    nbrFinish--;
                }

                coordonatesSpecialTiles = cChecker.checkEntitySpecialTile(entityTab[i], entityTabSettings[i], tileSize, mapTileNum, "up");
                if (coordonatesSpecialTiles[0] == -1) {
                    entityTabSettings[i][1] -= entityTabSettings[i][2];
                }
                else {
                    int k = 0;
                    boolean find = false;
                    int indexSpecialTile = 0;
                    while (find == false) {
                        if(specialTilesTabCoordonate[k][0] == coordonatesSpecialTiles[0] && specialTilesTabCoordonate[k][1] == coordonatesSpecialTiles[1]) {
                            find = true;
                            indexSpecialTile = k;
                        }
                        k++;
                    }
                    SpecialTiles tileSpecial = specialTilesTab[indexSpecialTile];
                    tileSpecial.actionTile(this, i, "up");
                }


                tileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (tileBlock == 9) {
                    nbrFinish++;
                }

                if(nbrFinish == nbrBlock) {
                    mapTileNum[col - 1][6] = 10;
                }
                else {
                    mapTileNum[col - 1][6] = 11;
                }
                break;
            case "down":
                oldTileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (oldTileBlock == 9) {
                    nbrFinish--;
                }
                coordonatesSpecialTiles = cChecker.checkEntitySpecialTile(entityTab[i], entityTabSettings[i], tileSize, mapTileNum, "down");
                if (coordonatesSpecialTiles[0] == -1) {
                    entityTabSettings[i][1] += entityTabSettings[i][2];
                }
                else {
                    int k = 0;
                    boolean find = false;
                    int indexSpecialTile = 0;
                    while (find == false) {
                        if(specialTilesTabCoordonate[k][0] == coordonatesSpecialTiles[0] && specialTilesTabCoordonate[k][1] == coordonatesSpecialTiles[1]) {
                            find = true;
                            indexSpecialTile = k;
                        }
                        k++;
                    }
                    SpecialTiles tileSpecial = specialTilesTab[indexSpecialTile];
                    tileSpecial.actionTile(this, i, "down");
                }


                tileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (tileBlock == 9) {
                    nbrFinish++;
                }

                if(nbrFinish == nbrBlock) {
                    mapTileNum[col - 1][6] = 10;
                }
                else {
                    mapTileNum[col - 1][6] = 11;
                }
                break;
            case "left":
                oldTileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (oldTileBlock == 9) {
                    nbrFinish--;
                }

                coordonatesSpecialTiles = cChecker.checkEntitySpecialTile(entityTab[i], entityTabSettings[i], tileSize, mapTileNum, "left");
                if (coordonatesSpecialTiles[0] == -1) {
                    entityTabSettings[i][0] -= entityTabSettings[i][2];
                }
                else {
                    int k = 0;
                    boolean find = false;
                    int indexSpecialTile = 0;
                    while (find == false) {
                        if(specialTilesTabCoordonate[k][0] == coordonatesSpecialTiles[0] && specialTilesTabCoordonate[k][1] == coordonatesSpecialTiles[1]) {
                            find = true;
                            indexSpecialTile = k;
                        }
                        k++;
                    }
                    SpecialTiles tileSpecial = specialTilesTab[indexSpecialTile];
                    tileSpecial.actionTile(this, i, "left");
                }


                tileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (tileBlock == 9) {
                    nbrFinish++;
                }

                if(nbrFinish == nbrBlock) {
                    mapTileNum[col - 1][6] = 10;
                }
                else {
                    mapTileNum[col - 1][6] = 11;
                }
                break;
            case "right":
                oldTileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (oldTileBlock == 9) {
                    nbrFinish--;
                }

                coordonatesSpecialTiles = cChecker.checkEntitySpecialTile(entityTab[i], entityTabSettings[i], tileSize, mapTileNum, "right");
                if (coordonatesSpecialTiles[0] == -1) {
                    entityTabSettings[i][0] += entityTabSettings[i][2];
                }
                else {
                    int k = 0;
                    boolean find = false;
                    int indexSpecialTile = 0;
                    while (find == false) {
                        if(specialTilesTabCoordonate[k][0] == coordonatesSpecialTiles[0] && specialTilesTabCoordonate[k][1] == coordonatesSpecialTiles[1]) {
                            find = true;
                            indexSpecialTile = k;
                        }
                        k++;
                    }
                    SpecialTiles tileSpecial = specialTilesTab[indexSpecialTile];
                    tileSpecial.actionTile(this, i, "right");
                }


                tileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (tileBlock == 9) {
                    nbrFinish++;
                }

                if(nbrFinish == nbrBlock) {
                    mapTileNum[col - 1][6] = 10;
                }
                else {
                    mapTileNum[col - 1][6] = 11;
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

	public void setNbrEntity(int nbrEntity) {
		this.nbrEntity = nbrEntity;
	}

    public void setNbrSpecialTiles(int nbrSpecialTiles) {
        this.nbrSpecialTiles = nbrSpecialTiles;
    }

    public int getTileSize() {
        return tileSize;
    }

    public void setCoordonateEntity(int i, int coordonates[]) {
        int[] newCoordinates = new int[]{coordonates[0], coordonates[1], entityTabSettings[i][2]};
        entityTabSettings[i] = newCoordinates;
    }

    public int[] getCoordonateSpecialTiles(int i) {
        return specialTilesTabCoordonate[i];
    }

    public void setNumLevel(int numLevel) {
        this.numLevel = numLevel;
    }
}
