package model.tiles;

public abstract class SpecialTiles extends Tile {
	protected SpecialTiles twinTile;

	public void setTwinTile(SpecialTiles twinTile) {
		this.twinTile = twinTile;
	}

	public SpecialTiles getTwinTile() {
		return twinTile;
	}

	public abstract void actionTiles();
}
