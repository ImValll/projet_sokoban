package model.tiles;

import model.GameManager;
import model.entity.Entity;

import java.util.Arrays;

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
}
