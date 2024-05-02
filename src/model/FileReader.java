package model;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;

public class FileReader {

	/**
	 * Constructeur de FileReader
	 */
	public FileReader() {
	}

	/**
	 * Récupère les informations (le type, les coordonées et la vitesse) des entités du niveau dans le txt correspondant
	 * @param filePath Chemin du txt du niveau choisis
	 * @return Renvoie la liste des éntités avec leur type, leurs coordonées et leur vitesse dans un tableau à double entrée
	 * (si une erreur se produit, renvoie un tableau de taille [0][0])
	 */
	public int[][] getSettingsEntity(String filePath, int tileSize, GameManager gM) {
		try {
			InputStream is = getClass().getResourceAsStream(filePath);
			BufferedReader br = new BufferedReader(new InputStreamReader(is));

			int nbrLine = 0;
			String line;
			br.mark(8192);
			while((line = br.readLine()) != null)
			{
				nbrLine++;
			}
			br.reset();

			int[][] entityMap = new int[nbrLine][4];

			for(int i = 0; i < nbrLine; i++) {
				line = br.readLine();

				String items[] = line.split(" ");

				entityMap[i][0] = Integer.parseInt(items[0]);
				entityMap[i][1] = Integer.parseInt(items[1]);
				entityMap[i][2] = Integer.parseInt(items[2]);
				if(items.length == 4) {
					entityMap[i][3] = Integer.parseInt(items[3]);
				}
				else {
					entityMap[i][3] = tileSize;
				}
			}
			br.close();
			gM.setNbrEntity(entityMap.length);
			return entityMap;
		}catch(Exception e) {
			System.out.println("Erreur de lecture du fichier d'entité");
			return new int[0][0];
		}
	}

	/**
	 * Récupère les informations (le type et les coordonées) des tiles spéciales du niveau dans le txt correspondant
	 * @param filePath Chemin du txt du niveau choisis
	 * @param gM Le GameManager
	 * @return Renvoie la liste des tiles spéciales avec leur type et leurs coordonées dans un tableau à double entrée
	 * (si une erreur se produit, renvoie un tableau de taille [0][0])
	 */
	public int[][] getSpecialTiles(String filePath, GameManager gM) {
		try {
			InputStream is = getClass().getResourceAsStream(filePath);
			BufferedReader br = new BufferedReader(new InputStreamReader(is));

			int nbrLine = 0;
			String line;
			br.mark(8192);
			while((line = br.readLine()) != null)
			{
				nbrLine++;
			}
			br.reset();

			int specialTilesMap[][] = new int[nbrLine][6];
			int nbrTiles = 0;

			for(int i = 0; i < nbrLine; i++) {
				line = br.readLine();

				String items[] = line.split(" ");

				specialTilesMap[i][0] = Integer.parseInt(items[0]);
				specialTilesMap[i][1] = Integer.parseInt(items[1]);
				specialTilesMap[i][2] = Integer.parseInt(items[2]);
				nbrTiles++;
				if(items.length >= 4) {
					specialTilesMap[i][3] = Integer.parseInt(items[3]);
					specialTilesMap[i][4] = Integer.parseInt(items[4]);
					specialTilesMap[i][5] = Integer.parseInt(items[5]);
					nbrTiles++;
				}
				else {
					specialTilesMap[i][3] = -1;
					specialTilesMap[i][4] = -1;
					specialTilesMap[i][5] = -1;
				}
			}
			br.close();
			gM.setNbrSpecialTiles(nbrTiles);
			return specialTilesMap;
		}catch(Exception e) {
			System.out.println("Erreur de lecture du fichier de special tiles");
			int specialTilesMap[][] = new int[0][0];
			return specialTilesMap;
		}
	}

	/**
	 * Récupère le design de la map du niveau dans le txt correspondant
	 * @param filePath Chemin du txt du niveau choisis
	 * @param maxScreenCol Le nombre de colonnes
	 * @param maxScreenRow Le nombre de lignes
	 * @return Renvoie la map du niveau dans un tableau à double entrée
	 * (si une erreur se produit, renvoie un tableau de taille [0][0])
	 */
	public int[][] loadMap(String filePath, int maxScreenCol, int maxScreenRow) {
		int mapTileNum[][] = new int[maxScreenCol][maxScreenRow];
		try {
			InputStream is = getClass().getResourceAsStream(filePath);
			BufferedReader br = new BufferedReader(new InputStreamReader(is));

			int col = 0;
			int row = 0;
			while(col < maxScreenCol && row < maxScreenRow) {
				String line = br.readLine();

				while(col < maxScreenCol) {
					String numbers[] = line.split(" ");

					int num = Integer.parseInt(numbers[col]);

					mapTileNum[col][row] = num;
					col++;
				}
				if(col == maxScreenCol) {
					col = 0;
					row++;
				}
			}
			br.close();

			return mapTileNum;
		}catch(Exception e) {
			for(int i = 0; i < maxScreenCol; i++) {
				for(int j = 0; j < maxScreenRow; j++) {
					mapTileNum[i][j] = 0;
				}
			}
			return mapTileNum;
		}
	}
}
