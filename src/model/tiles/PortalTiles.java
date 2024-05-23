package model.tiles;

import model.GameManager;

public class PortalTiles extends SpecialTiles{

	/**
	 * Constructeur de PortalTiles
	 * @param indexTab Son indice dans le tableau des tiles speciales
	 */
	public PortalTiles(int indexTab) {
		super(indexTab);
	}

	/**
	 * Quand le joueur entre dans le portail le téléporte une case plus loin que le portail jumelé dans la même direction que son entrée
	 * @param gameM Le game manager
	 * @param indexEntity L'indice de l'entité dans le tableau des entités
	 * @param direction La direction par laquelle entre l'entité
	 */
	@Override
	public void actionTile(GameManager gameM, int indexEntity, String direction) {
		int[] coordonateTwin = gameM.getCoordonateSpecialTiles(twinTile.indexTab);
		int[] finalCoordonates;

		switch (direction) {
			case "up":
				finalCoordonates = new int[]{coordonateTwin[0] * gameM.getTileSize(), coordonateTwin[1] * gameM.getTileSize() - gameM.getTileSize()};
				gameM.setCoordonateEntity(indexEntity, finalCoordonates);
				break;
			case "down":
				finalCoordonates = new int[]{coordonateTwin[0] * gameM.getTileSize(), coordonateTwin[1] * gameM.getTileSize() + gameM.getTileSize()};
				gameM.setCoordonateEntity(indexEntity, finalCoordonates);
				break;
			case "left":
				finalCoordonates = new int[]{coordonateTwin[0] * gameM.getTileSize() - gameM.getTileSize(), coordonateTwin[1] * gameM.getTileSize()};
				gameM.setCoordonateEntity(indexEntity, finalCoordonates);
				break;
			case "right":
				finalCoordonates = new int[]{coordonateTwin[0] * gameM.getTileSize() + gameM.getTileSize(), coordonateTwin[1] * gameM.getTileSize()};
				gameM.setCoordonateEntity(indexEntity, finalCoordonates);
				break;
		}
	}

	/**
	 * Vérifie si l'entité peut utiliser le portail
	 * @param gameM le GameManager
	 * @param indexEntity L'index de l'entité dans le tableau des entités
	 * @param direction La direction de déplacement de l'entité
	 * @return Renvoie si le portail peut être utilisée ou non
	 */
	@Override
	public boolean canBeUse(GameManager gameM, int indexEntity, String direction) {
		int[] coordonateTwin = gameM.getCoordonateSpecialTiles(twinTile.indexTab);
		int[] newCoordonate;
		boolean canMove = true;

		switch (direction) {
			case "up":
				newCoordonate = new int[]{coordonateTwin[0] * gameM.getTileSize(), coordonateTwin[1] * gameM.getTileSize() - gameM.getTileSize(), 0};
				if(!gameM.getEntityTab()[indexEntity].canMove(direction, indexEntity, gameM, newCoordonate)) {
					canMove = false;
				}
				break;

			case "down":
				newCoordonate = new int[]{coordonateTwin[0] * gameM.getTileSize(), coordonateTwin[1] * gameM.getTileSize() + gameM.getTileSize(), 0};
				if(!gameM.getEntityTab()[indexEntity].canMove(direction, indexEntity, gameM, newCoordonate)) {
					canMove = false;
				}
				break;

			case "left":
				newCoordonate = new int[]{coordonateTwin[0] * gameM.getTileSize() - gameM.getTileSize(), coordonateTwin[1] * gameM.getTileSize(), 0};
				if(!gameM.getEntityTab()[indexEntity].canMove(direction, indexEntity, gameM, newCoordonate)) {
					canMove = false;
				}
				break;

			case "right":
				newCoordonate = new int[]{coordonateTwin[0] * gameM.getTileSize() + gameM.getTileSize(), coordonateTwin[1] * gameM.getTileSize(), 0};
				if(!gameM.getEntityTab()[indexEntity].canMove(direction, indexEntity, gameM, newCoordonate)) {
					canMove = false;
				}
				break;
		}

		return canMove;
	}
}
