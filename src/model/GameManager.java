package model;

import model.entity.Block;
import model.entity.Entity;
import model.entity.Player;
import model.tiles.IceTiles;
import model.tiles.PortalTiles;
import model.tiles.SpecialTiles;
import model.tiles.TileManager;
import view.GamePanel;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Observable;

public class GameManager extends Observable {

    private int tileSize;                   //Définit la taille d'une case
    private int row;                        //Définit le nombre de lignes
    private int col;                        //Définit le nombre de colonne

    private TileManager tileM = new TileManager();      //La classe TileManager
    private CollisionChecker cChecker = new CollisionChecker(); //La classe CollisionChecker (contient toutes les fonctions qui vérifient les collisions)
	private FileReader fReader = new FileReader();      //La classe FileReader (charge les fichiers des niveaux)

	private int mapTileNum[][];             // Liste des cases lu dans le fichier txt du niveau
    private int nbrBlock;                   // Compte le nombre de blocks en jeu
    private int nbrFinish;                  // Compte le nombre de blocks sur des plaques de pressions

    private int entityMap[][];              // Liste des entités lu dans le fichier txt du niveau
    private int entityTabSettings[][];      // Liste des coordonnées et des vitesse des entités en jeu
    private Entity entityTab[];             // Listes des entitéss en jeu
    private int nbrEntity;                  // Nombre d'entité en jeu dans le niveau

	private int specialTilesTabCoordonate[][];	    // Liste des coordonnées des cases spéciales en jeu
    private SpecialTiles specialTilesTab[];	        // Liste des cases spéciales en jeu
    private int specialTilesMap[][];                // Liste des cases spéciales lu dans le fichier txt du niveau
    private int nbrSpecialTiles;

    private int numLevel;           // Numéro du niveau

    /**
     * Constructeur de la classe GameManager, définit le numéro de niveau à 0 et lance la fonction setSettings
     */
    public GameManager() {
        this.numLevel = 0;
    }

    /**
     * Initialise les paramètres du niveau (place les tiles, les entités et les tiles specials du niveau)
     */
    public void setSettings() {
        nbrBlock = 0;
        // Choisit les fichiers à load en fonction du niveau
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

        //Ajoute toutes les entité dans le tableau qui les stock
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

        //Ajoute toutes les cases speciales dans le tableau qui les stocke
        int j = 0;
        for (int i = 0; i < specialTilesMap.length; i++) {
            specialTilesTabCoordonate[j][0] = specialTilesMap[i][1];
            specialTilesTabCoordonate[j][1] = specialTilesMap[i][2];
            if (specialTilesMap[i][0] == 0) {
                mapTileNum[specialTilesMap[i][1]][specialTilesMap[i][2]] = 13;
                specialTilesTab[j] = new PortalTiles(j);
            }
            else if (specialTilesMap[i][0] == 1) {
                mapTileNum[specialTilesMap[i][1]][specialTilesMap[i][2]] = 14;
                specialTilesTab[j] = new IceTiles(j);
            }

            j++;
            if(specialTilesMap[i][3] != -1) {
                specialTilesTabCoordonate[j][0] = specialTilesMap[i][4];
                specialTilesTabCoordonate[j][1] = specialTilesMap[i][5];
                if (specialTilesMap[i][3] == 0) {
                    mapTileNum[specialTilesMap[i][4]][specialTilesMap[i][5]] = 13;
                    specialTilesTab[j] = new PortalTiles(j);
                }
                else if (specialTilesMap[i][3] == 1) {
                    mapTileNum[specialTilesMap[i][4]][specialTilesMap[i][5]] = 14;
                    specialTilesTab[j] = new IceTiles(j);
                }

                specialTilesTab[j - 1].setTwinTile(specialTilesTab[j]);
                specialTilesTab[j].setTwinTile(specialTilesTab[j - 1]);

                j++;
            }
        }

        nbrFinish = 0;

        setChanged();
        notifyObservers();
    }

    /**
     * Lorsque que le joueur passe au niveau suivant, ajoute un à numLevel et appelle setSettings
     */
    public void nextLevel() {
        numLevel++;
        setSettings();
    }

    /**
     * Ce qu'il se passe quand une des touches de déplacement est appuyée
     * @param direction La direction de la touche appuyée
     */
    public void refresh(String direction) {
        update(direction);
        setChanged();
        notifyObservers();
    }

    /**
     * Fonction qui update les coordonnées des entités
     * @param direction La direction où le joueur doit bouger
     */
    public void update(String direction) {
        updatePlayer(direction);
    }

    /**
     * Met à jour les coordonnées du joueur s'il peut se déplacer
     * @param direction La direction où le joueur doit se déplacer
     */
    public void updatePlayer(String direction) {

        if(true) {

            entityTab[0].setDirection(direction);

            //CHECK TILE COLLISION
            boolean collisionOn;
            collisionOn = cChecker.checkEntityTile(entityTab[0], entityTabSettings[0], tileSize, tileM, mapTileNum);

            //S'il n'y a pas de mur devant le joueur
            if(!collisionOn) {

                boolean avancer = false;
                int i = 1;
                int j = 1;

                //Vérifie la direction et fais presque la même chose pour les 4 directions
                switch(entityTab[0].getDirection()) {
                    case "up":

                        //Parcourt toutes les entités en jeu et s'arrête s'il les as toutes parcouru, si le joueur ne
                        // pourra pas avancer ou si le joueur à pu avancer
                        while(i < entityTabSettings.length && !collisionOn && !avancer) {

                            //Vérifie si l'entité est un block
                            if(entityTab[i] instanceof Block) {

                                //Vérifie si le joueur touche ce block
                                if(cChecker.checkEntityEntity(entityTab[0], entityTab[i], "up", entityTabSettings[0], entityTabSettings[i], tileSize)) {

                                    //Vérifie s'il y a un mur devant le block
                                    if(!cChecker.checkBlock(entityTab[i], entityTabSettings[i], tileSize, tileM, mapTileNum, "up")) {

                                        //Parcourt toutes les entités en jeu et s'arrête si elle ont toute été parcourue
                                        //ou si le block et le joueur ne peuvent pas avancer
                                        while (j < entityTabSettings.length && !collisionOn) {
                                            //Vérifie que l'entité sélectionnée n'est pas le block vérifié
                                            if(j != i) {
                                                //Vérifie que le block ne touche pas l'entité s'il avance
                                                if(cChecker.checkEntityEntity(entityTab[i], entityTab[j], "up", entityTabSettings[i], entityTabSettings[j], tileSize)) {
                                                    collisionOn = true;
                                                }
                                            }
                                            j++;
                                        }

                                        //Si le block peut avancer, appele la fonction qui le fais avancer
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

                        //Si le joueur peut avancer
                        if (!collisionOn) {
                            //Vérifie si le joueur s'apprête à toucher une case spéciale
                            int coordonatesSpecialTiles[] = cChecker.checkEntitySpecialTile(entityTab[0], entityTabSettings[0], tileSize, mapTileNum, "up");
                            //Si aucune case spécial n'a été trouvée
                            if (coordonatesSpecialTiles[0] == -1) {
                                entityTabSettings[0][1] -= entityTabSettings[0][2];
                            }
                            else {
                                int k = 0;
                                boolean find = false;
                                int indexSpecialTile = 0;
                                //Boucle qui va chercher la special tile en question
                                while (find == false) {
                                    //Si elle est trouvée, enregistre son indice dans le tableau et arrête la boucle
                                    if(specialTilesTabCoordonate[k][0] == coordonatesSpecialTiles[0] && specialTilesTabCoordonate[k][1] == coordonatesSpecialTiles[1]) {
                                        find = true;
                                        indexSpecialTile = k;
                                    }
                                    k++;
                                }
                                //Appelle la fonction qui gère ce qu'il se passe quand le joueur touche cette tile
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


            //Cette partie sert à modifier l'image du joueur tout les 8 déplacements
            entityTab[0].setSpriteCounter(entityTab[0].getSpriteCounter() + 1);
            if(entityTab[0].getSpriteCounter() > 6) {
                if(entityTab[0].getSpriteNum() != 4) {
                    entityTab[0].setSpriteNum(entityTab[0].getSpriteNum() + 1);
                }
                else {
                    entityTab[0].setSpriteNum(1);
                }
                entityTab[0].setSpriteCounter(0);
            }
        }
//entityTab[0].setDirection("static");
    }

    /**
     * Met à jour les coordonées du block
     * @param direction String contenant la direction où il doit se déplacer
     * @param i L'indice du block dans le tableau contenant les entités
     */
    public void updateBlock(String direction, int i) {
        int oldTileBlock;
        int tileBlock;
        int[] coordonatesSpecialTiles;
        switch (direction) {
            case "up":
                //Si le block quitte une plaque de pression, diminue de 1 le nombre de nbrFinish
                oldTileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (oldTileBlock == 9) {
                    nbrFinish--;
                }

                //Vérifie si le block va toucher une case spécial
                coordonatesSpecialTiles = cChecker.checkEntitySpecialTile(entityTab[i], entityTabSettings[i], tileSize, mapTileNum, "up");
                //Si ça n'est pas le cas
                if (coordonatesSpecialTiles[0] == -1) {
                    entityTabSettings[i][1] -= entityTabSettings[i][2];
                }
                else {
                    int k = 0;
                    boolean find = false;
                    int indexSpecialTile = 0;
                    //Cherche la case special en question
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

                //Ajoute un à nbrFinish si le block est arrivé sur une plaque de pression
                tileBlock = mapTileNum[entityTabSettings[i][0]/tileSize][entityTabSettings[i][1]/tileSize];
                if (tileBlock == 9) {
                    nbrFinish++;
                }

                //Si toutes les plaques sont appuyées, change la porte en ouverte et sinon la remet en fermée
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

    /**
     * Getter de la liste imbriqué des tiles
     * @return Renvoie la liste imbriquée
     */
    public int[][] getMapTileNum() {
        return mapTileNum;
    }

    /**
     * Getter du TileManager
     * @return Renvoie une classe TileManager
     */
    public TileManager getTileM() {
        return tileM;
    }

    /**
     * Getter du joueur Player
     * @return Renvoie une entité qui correspond au joueur
     */
    public Entity getPlayer() {
        return entityTab[0];
    }

    /**
     * Getter des blocks en jeu
     * @return Renvoie une liste d'entités contenant tout les blocks en jeu
     */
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

    /**
     * Getter des coordonnées des blocks en jeu
     * @return Renvoie une liste imbriqué contenant les coordonées des blocks en jeu
     */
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

    /**
     * Getter du tableau d'entité
     * @return Renvoie un tableau imbriqué des entitées en jeu
     */
    public int[][] getEntityTabSettings() {
        return entityTabSettings;
    }

    /**
     * Getter de entityTab
     * @return renvoie le tableau des entité
     */
    public Entity[] getEntityTab() {
        return entityTab;
    }

    /**
     * Setter du nombre d'entité en jeu
     * @param nbrEntity Le nombre d'entité à mettre en jeu
     */
	public void setNbrEntity(int nbrEntity) {
		this.nbrEntity = nbrEntity;
	}

    /**
     * Setter du nombre de cases spéciales
     * @param nbrSpecialTiles Le nombre de cases spéciales en jeu
     */
    public void setNbrSpecialTiles(int nbrSpecialTiles) {
        this.nbrSpecialTiles = nbrSpecialTiles;
    }

    /**
     * Getter de CollisionChecker
     * @return renvoie le CollisionChecker
     */
    public CollisionChecker getcChecker() {
        return cChecker;
    }

    /**
     * Getter de la tailles des cases
     * @return Renvoie la tailles des cases
     */
    public int getTileSize() {
        return tileSize;
    }

    /**
     * Setter des coordonées d'une entité
     * @param i L'indice de l'entité dans le tableau des entité
     * @param coordonates Les nouvelles coordonées de l'entité
     */
    public void setCoordonateEntity(int i, int coordonates[]) {
        int[] newCoordinates = new int[]{coordonates[0], coordonates[1], entityTabSettings[i][2]};
        entityTabSettings[i] = newCoordinates;
    }

    /**
     * Getter des coordonées d'une case special
     * @param i L'indice de la case spécial dans le tableau des cases spéciales
     * @return Renvoie les coordonées de cette case spéciale
     */
    public int[] getCoordonateSpecialTiles(int i) {
        return specialTilesTabCoordonate[i];
    }

    /**
     * Getter d'une case spéciale
     * @param i L'index de la case spéciale à renvoyer
     * @return Renvoie la case spéciale demandée
     */
    public SpecialTiles getSpecialTilesTab(int i) {
        return specialTilesTab[i];
    }

    /**
     * Setter du numéro du niveau
     * @param numLevel Le numéro du niveau en question à set
     */
    public void setNumLevel(int numLevel) {
        this.numLevel = numLevel;
    }

    /**
     * Setter de tileSize
     * @param tileSize La nouvelle valeur de la taille des tiles du jeu
     */
    public void setTileSize(int tileSize) {
        this.tileSize = tileSize;
    }

    /**
     * Setter de row
     * @param row La nouvelle valeur du nombre de lignes en jeu
     */
    public void setRow(int row) {
        this.row = row;
    }

    /**
     * Setter de col
     * @param col La nouvelle valeur du nombre de colonnes en jeu
     */
    public void setCol(int col) {
        this.col = col;
    }
}
