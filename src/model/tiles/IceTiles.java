package model.tiles;

import model.GameManager;

public class IceTiles extends SpecialTiles {

	/**
	 * Constructeur de IceTiles
	 * @param indexTab Son index dans le tableau des cases spéciales
	 */
	public IceTiles(int indexTab) {
		super(indexTab);
	}

	/**
	 * Ce qu'il se passe quand l'entité marche sur un bloc de glace : avance de la vitesse de l'entité puis vérifie elle
	 * est à nouveau sur une case spécial
	 * @param gameM Le game manager
	 * @param indexEntity L'indice de l'entité dans le tableau des entités
	 * @param direction La direction par laquelle entre l'entité
	 */
	@Override
	public void actionTile(GameManager gameM, int indexEntity, String direction) {
		int[] finalCoordonates;
		int[] oldCoordonateEntity = gameM.getEntityTabSettings()[indexEntity];
		boolean stop = false;

		switch (direction) {
			case "up":
				finalCoordonates = new int[]{gameM.getEntityTabSettings()[indexEntity][0], gameM.getEntityTabSettings()[indexEntity][1] - gameM.getEntityTabSettings()[indexEntity][2]};

				if(gameM.getEntityTab()[indexEntity].canMove(direction, indexEntity, gameM, gameM.getEntityTabSettings()[indexEntity])) {
					gameM.setCoordonateEntity(indexEntity, finalCoordonates);
				}
				else {
					stop = true;
				}

				break;
			case "down":
				finalCoordonates = new int[]{gameM.getEntityTabSettings()[indexEntity][0], gameM.getEntityTabSettings()[indexEntity][1] + gameM.getEntityTabSettings()[indexEntity][2]};

				if(gameM.getEntityTab()[indexEntity].canMove(direction, indexEntity, gameM, gameM.getEntityTabSettings()[indexEntity])) {
					gameM.setCoordonateEntity(indexEntity, finalCoordonates);
				}
				else {
					stop = true;
				}

				break;
			case "left":
				finalCoordonates = new int[]{gameM.getEntityTabSettings()[indexEntity][0] - gameM.getEntityTabSettings()[indexEntity][2], gameM.getEntityTabSettings()[indexEntity][1]};

				if(gameM.getEntityTab()[indexEntity].canMove(direction, indexEntity, gameM, gameM.getEntityTabSettings()[indexEntity])) {
					gameM.setCoordonateEntity(indexEntity, finalCoordonates);
				}
				else {
					stop = true;
				}

				break;
			case "right":
				finalCoordonates = new int[]{gameM.getEntityTabSettings()[indexEntity][0] + gameM.getEntityTabSettings()[indexEntity][2], gameM.getEntityTabSettings()[indexEntity][1]};

				if(gameM.getEntityTab()[indexEntity].canMove(direction, indexEntity, gameM, gameM.getEntityTabSettings()[indexEntity])) {
					gameM.setCoordonateEntity(indexEntity, finalCoordonates);
				}
				else {
					stop = true;
				}

				break;
		}

		if(!stop) {
			int[] coordonatesSpecialTiles = gameM.getcChecker().checkEntitySpecialTile(gameM.getEntityTab()[indexEntity], oldCoordonateEntity, gameM.getTileSize(), gameM.getMapTileNum(), direction);
			if(coordonatesSpecialTiles[0] != -1) {
				int k = 0;
				boolean find = false;
				int indexSpecialTile = 0;
				//Boucle qui va chercher la special tile en question
				while (!find) {
					//Si elle est trouvée, enregistre son indice dans le tableau et arrête la boucle
					if(gameM.getCoordonateSpecialTiles(k)[0] == coordonatesSpecialTiles[0] && gameM.getCoordonateSpecialTiles(k)[1] == coordonatesSpecialTiles[1]) {
						find = true;
						indexSpecialTile = k;
					}
					k++;
				}
				//Appelle la fonction qui gère ce qu'il se passe quand le joueur touche cette tile
				SpecialTiles tileSpecial = gameM.getSpecialTilesTab(indexSpecialTile);
				tileSpecial.actionTile(gameM, indexEntity, direction);
			}
		}
	}

	/**
	 * Vérifie si l'entité peut utiliser le bloc de glace
	 * @param gameM le GameManager
	 * @param indexEntity L'index de l'entité dans le tableau des entités
	 * @param direction La direction de déplacement de l'entité
	 * @return Renvoie si le bloc de glace peut être utilisée ou non
	 */
	@Override
	public boolean canBeUse(GameManager gameM, int indexEntity, String direction) {
		return true;
	}
}
