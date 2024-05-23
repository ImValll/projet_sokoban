package model.tiles;

import model.GameManager;

public class DoorTiles extends SpecialTiles{

    /**
     * Constructeur de DoorTile
     * @param indexTab L'indice de la tile dans le tableau des tiles speciales
     */
    public DoorTiles(int indexTab) {
        super(indexTab);
    }

    /**
     * Quand la porte est ouverte on peut se déplacer dessus normalement
     * @param gameM Le game manager
     * @param indexEntity L'indice de l'entité dans le tableau des entités
     * @param direction La direction par laquelle entre l'entité
     */

    @Override
    public void actionTile(GameManager gameM, int indexEntity, String direction) {

        switch (direction) {
            case "up":
                gameM.getEntityTabSettings()[0][1] -= gameM.getEntityTabSettings()[0][2];
                break;
            case "down":
                gameM.getEntityTabSettings()[0][1] += gameM.getEntityTabSettings()[0][2];
                break;
            case "left":
                gameM.getEntityTabSettings()[0][0] -= gameM.getEntityTabSettings()[0][2];
                break;
            case "right":
                gameM.getEntityTabSettings()[0][0]  += gameM.getEntityTabSettings()[0][2];
                break;
        }
    }

    /**
     * Vérifie si l'entité peut utiliser la porte
     * @param gameM le GameManager
     * @param indexEntity L'index de l'entité dans le tableau des entités
     * @param direction La direction de déplacement de l'entité
     * @return Renvoie si la porte peut être utilisée ou non
     */
    @Override
    public boolean canBeUse(GameManager gameM, int indexEntity, String direction) {
        return true;
    }
}
