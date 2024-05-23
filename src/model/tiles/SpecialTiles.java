package model.tiles;

import model.GameManager;

public abstract class SpecialTiles extends Tile {
	protected SpecialTiles twinTile;	//La soeur jumelle de tile spécial (2 portail ensemble ou une porte et son intérupteur par exemple)
	protected int indexTab;				//Son indice dans le tableau des cases spéciales

	/**
	 * Constructeur de SpecialTiles
	 * @param indexTab L'indice de la tile dans le tableau des tiles speciales
	 */
	public SpecialTiles(int indexTab) {
		this.indexTab = indexTab;
	}

	/**
	 * Définit la tile jumelle de la tile
	 * @param twinTile La tile jumelle
	 */
	public void setTwinTile(SpecialTiles twinTile) {
		this.twinTile = twinTile;
	}

	/**
	 * Ce qu'il se passe quand le joueur touche la tile spécial
	 * @param gameM Le game manager
	 * @param indexEntity L'indice de l'entité dans le tableau des entités
	 * @param direction La direction par laquelle entre l'entité
	 */
	public abstract void actionTile(GameManager gameM, int indexEntity, String direction);

	/**
	 * Vérifie si l'entité peut utiliser la case spéciale
	 * @param gameM le GameManager
	 * @param indexEntity L'index de l'entité dans le tableau des entités
	 * @param direction La direction de déplacement de l'entité
	 * @return Renvoie si la case spéciale peut être utilisée ou non
	 */
	public abstract boolean canBeUse(GameManager gameM, int indexEntity, String direction);
}
