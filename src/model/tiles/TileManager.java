package model.tiles;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class TileManager {

    public Tile[] tile;

    public TileManager() {

        tile = new Tile[14];

        getTileimage();
    }

    public void getTileimage() {
        try {

            tile[0] = new Tile();
            tile[0].image = ImageIO.read(getClass().getResourceAsStream("/tiles/floor_01.png"));

            tile[1] = new Tile();
            tile[1].image = ImageIO.read(getClass().getResourceAsStream("/tiles/wall_01.png"));
            tile[1].collision = true;

            tile[2] = new Tile();
            tile[2].image = ImageIO.read(getClass().getResourceAsStream("/tiles/wall_02.png"));
            tile[2].collision = true;

            tile[3] = new Tile();
            tile[3].image = ImageIO.read(getClass().getResourceAsStream("/tiles/wall_03.png"));
            tile[3].collision = true;

            tile[4] = new Tile();
            tile[4].image = ImageIO.read(getClass().getResourceAsStream("/tiles/wall_04.png"));
            tile[4].collision = true;

            tile[5] = new Tile();
            tile[5].image = ImageIO.read(getClass().getResourceAsStream("/tiles/corner_01.png"));
            tile[5].collision = true;

            tile[6] = new Tile();
            tile[6].image = ImageIO.read(getClass().getResourceAsStream("/tiles/corner_02.png"));
            tile[6].collision = true;

            tile[7] = new Tile();
            tile[7].image = ImageIO.read(getClass().getResourceAsStream("/tiles/corner_03.png"));
            tile[7].collision = true;

            tile[8] = new Tile();
            tile[8].image = ImageIO.read(getClass().getResourceAsStream("/tiles/corner_04.png"));
            tile[8].collision = true;

            tile[9] = new Tile();
            tile[9].image = ImageIO.read(getClass().getResourceAsStream("/tiles/corner_04.png"));
            tile[9].finish = true;

            tile[10] = new Tile();
            tile[10].image = ImageIO.read(getClass().getResourceAsStream("/tiles/door_01.png"));
            tile[10].exit = true;

            tile[11] = new Tile();
            tile[11].image = ImageIO.read(getClass().getResourceAsStream("/tiles/door_02.png"));
            tile[11].collision = true;

            tile[12] = new Tile();
            tile[12].image = ImageIO.read(getClass().getResourceAsStream("/tiles/wall_inside_01.png"));
            tile[12].collision = true;

            // A partir d'ici : Tiles spécial, si on ajoute une tile normal, augmenter l'index de toute les tiles spéciales
            // Et modifier 8 lignes dans la fonction checkEntitySpecialTile de CollisionChecker.
            tile[13] = new Tile();
            tile[13].image = ImageIO.read(getClass().getResourceAsStream("/tiles/corner_01.png"));
        }catch(IOException e) {
            e.printStackTrace();
        }
    }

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

    public BufferedImage getTileIndex(int index) {
        return tile[index].getImage();
    }

}
