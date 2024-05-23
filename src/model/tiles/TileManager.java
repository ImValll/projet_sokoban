package model.tiles;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class TileManager {

    public Tile[] tile;     //Tableau qui va contenir les images de toutes les tiles possibles

    /**
     * Constructeur de TileManager, appelle la fonction qui charge les images des tiles
     */
    public TileManager() {

        tile = new Tile[19];

        loadImage();
    }

    /**
     * Charge les images des tiles
     */
    public void loadImage() {
        try {

            tile[0] = new Tile();       //Le sol
            tile[0].image = ImageIO.read(getClass().getResourceAsStream("/tiles/floor_01.png"));

            tile[1] = new Tile();       //Le mur du haut
            tile[1].image = ImageIO.read(getClass().getResourceAsStream("/tiles/wall_01.png"));
            tile[1].collision = true;

            tile[2] = new Tile();       //Le mur de droite
            tile[2].image = ImageIO.read(getClass().getResourceAsStream("/tiles/wall_02.png"));
            tile[2].collision = true;

            tile[3] = new Tile();       //Le mur de bas
            tile[3].image = ImageIO.read(getClass().getResourceAsStream("/tiles/wall_03.png"));
            tile[3].collision = true;

            tile[4] = new Tile();       //Le mur de gauche
            tile[4].image = ImageIO.read(getClass().getResourceAsStream("/tiles/wall_04.png"));
            tile[4].collision = true;

            tile[5] = new Tile();       //Le coin en haut à gauche
            tile[5].image = ImageIO.read(getClass().getResourceAsStream("/tiles/corner_01.png"));
            tile[5].collision = true;

            tile[6] = new Tile();       //Le coin en haut à droite
            tile[6].image = ImageIO.read(getClass().getResourceAsStream("/tiles/corner_02.png"));
            tile[6].collision = true;

            tile[7] = new Tile();       //Le coin en bas à droite
            tile[7].image = ImageIO.read(getClass().getResourceAsStream("/tiles/corner_03.png"));
            tile[7].collision = true;

            tile[8] = new Tile();       //Le coin en bas à gauche
            tile[8].image = ImageIO.read(getClass().getResourceAsStream("/tiles/corner_04.png"));
            tile[8].collision = true;

            tile[9] = new Tile();       //Les plaques de pression
            tile[9].image = ImageIO.read(getClass().getResourceAsStream("/tiles/pressure_plate_01.png"));
            tile[9].finish = true;

            tile[10] = new Tile();      //La porte fermée
            tile[10].image = ImageIO.read(getClass().getResourceAsStream("/tiles/door_01.png"));
            tile[10].exit = true;

            tile[11] = new Tile();      //La porte ouverte
            tile[11].image = ImageIO.read(getClass().getResourceAsStream("/tiles/door_02.png"));
            tile[11].collision = true;

            tile[12] = new Tile();      //Les murs intérieurs
            tile[12].image = ImageIO.read(getClass().getResourceAsStream("/tiles/wall_inside_01.png"));
            tile[12].collision = true;

            // A partir d'ici : Tiles spécial, si on ajoute une tile normal, augmenter l'index de toute les tiles spéciales
            // Et modifier 8 lignes dans la fonction checkEntitySpecialTile de CollisionChecker.

            // Si on ajoute une case spécial : ajouter sa classe, modifier loadImage de Tile Manager et ajouter son image
            // Modifier le GameManager

            tile[13] = new Tile();  //Les portails
            tile[13].image = ImageIO.read(getClass().getResourceAsStream("/tiles/portal_01.png"));

            tile[14] = new Tile();  //Les blocs de glaces
            tile[14].image = ImageIO.read(getClass().getResourceAsStream("/tiles/ice_01.png"));

            tile[15] = new Tile();  //Levier fermé
            tile[15].image = ImageIO.read(getClass().getResourceAsStream("/tiles/lever_02.png"));

            tile[16] = new Tile(); //Levier ouvert
            tile[16].image = ImageIO.read(getClass().getResourceAsStream("/tiles/lever_01.png"));

            tile[17] = new Tile();  //Porte spéciale ouverte
            tile[17].image = ImageIO.read(getClass().getResourceAsStream("/tiles/door_02.png"));
            tile[17].collision = true;

            tile[18] = new Tile();  //Porte spéciale fermée
            tile[18].image = ImageIO.read(getClass().getResourceAsStream("/tiles/door_01.png"));

        }catch(IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * Getter de l'image de la case en fonction de son indice
     * @param index L'indice de l'image
     * @return Renvoie l'image demandée
     */
    public BufferedImage getTileIndex(int index) {
        return tile[index].getImage();
    }

}
