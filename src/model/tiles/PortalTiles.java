package model.tiles;

import model.GameManager;
import model.entity.Entity;

import java.util.Arrays;

public class PortalTiles extends SpecialTiles{

	public PortalTiles(int indexTab) {
		super(indexTab);
	}

	@Override
	public void actionTile(GameManager gameM, int indexEntity, String direction) {
		int coordonateTwin[] = gameM.getCoordonateSpecialTiles(twinTile.indexTab);
		int finalCoordonates[];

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
