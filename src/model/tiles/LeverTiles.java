package model.tiles;

import model.GameManager;
import model.entity.Player;

public class LeverTiles extends SpecialTiles{

    protected boolean State = false;

    /**
     * Constructeur de SpecialTiles
     *
     * @param indexTab L'indice de la tile dans le tableau des tiles speciales
     */
    public LeverTiles(int indexTab) {
        super(indexTab);
    }

    /**
     * Change l'état de levier et l'image lorsque le joueur fonce dessus
     * @param gameM Le game manager
     * @param indexEntity L'indice de l'entité dans le tableau des entités
     * @param direction La direction par laquelle entre l'entité
     */
    @Override
    public void actionTile(GameManager gameM, int indexEntity, String direction) {
        int[] coordonateDoor = gameM.getCoordonateSpecialTiles(twinTile.indexTab);
        int[] coordonateLever = gameM.getCoordonateSpecialTiles(indexEntity);
        if (State) {
            gameM.setMapTileNum(coordonateDoor[0],coordonateDoor[1],17);
            gameM.setMapTileNum(coordonateLever[0],coordonateLever[1],15);
            this.State = false;
        }
        else {
            gameM.setMapTileNum(coordonateDoor[0],coordonateDoor[1],18);
            gameM.setMapTileNum(coordonateLever[0],coordonateLever[1],16);
            this.State = true;
        }
    }

    /**
     * Vérifie si l'entité peut utiliser le levier
     * @param gameM le GameManager
     * @param indexEntity L'index de l'entité dans le tableau des entités
     * @param direction La direction de déplacement de l'entité
     * @return Renvoie si le levier peut être utilisée ou non
     */
    @Override
    public boolean canBeUse(GameManager gameM, int indexEntity, String direction) {
        if (gameM.getEntityTab()[indexEntity] instanceof Player) {
            return true;
        }
        return false;
    }
}
