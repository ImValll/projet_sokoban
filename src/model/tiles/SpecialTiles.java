package model.tiles;

import model.GameManager;

public abstract class SpecialTiles extends Tile {
	protected SpecialTiles twinTile;
	protected int indexTab;

	public SpecialTiles(int indexTab) {
		this.indexTab = indexTab;
	}

	public void setTwinTile(SpecialTiles twinTile) {
		this.twinTile = twinTile;
	}

	public SpecialTiles getTwinTile() {
		return twinTile;
	}

	public abstract void actionTile(GameManager gameM, int indexEntity, String direction);
}
