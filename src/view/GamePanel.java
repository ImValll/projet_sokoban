package view;

import controller.KeyHandler;
import model.GameManager;
import model.entity.Entity;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class GamePanel extends JPanel {

    // SCREEN SETTINGS
    private final int originalTilesSize = 32;   //16x16 tile
    private final int scale = 2;                // Multiplicateur de la taille pour l'affichage

    private final int tileSize = originalTilesSize * scale; // 48x48 tile
    private final int maxScreenCol = 16;        // Nombre de colonnes
    private final int maxScreenRow = 12;        // Nombre de lignes

    private final GameManager gameM;
	//private Thread gameThread;

    /**
     * Constructeur de la classe GamePanel
     * @param gameM Le GameManager
     */
    public GamePanel(GameManager gameM) {
        this.gameM = gameM;
        this.gameM.setTileSize(tileSize);
        this.gameM.setCol(maxScreenCol);
        this.gameM.setRow(maxScreenRow);
        this.gameM.setSettings();

		KeyHandler keyH = new KeyHandler(gameM);

		int screenWidth = tileSize * maxScreenCol;      // 796 pixels
		int screenHeight = tileSize * maxScreenRow;     // 576 pixels

		this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    /**
     * Appelle les fonciton qui affiche la nouvelle grille après l'update des entités. Affiche dans l'ordre : les cases, le block, le joueur
     * @param g the <code>Graphics</code> object to protect
     */
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;
        drawTiles(g2);
        drawBlock(g2);
        drawPlayer(g2);
        g2.dispose();
    }

    /**
     * Affiche les cases
     * @param g2 Paramètre graphique
     */
    public void drawTiles(Graphics2D g2) {

        int col = 0;
        int row = 0;
        int x = 0;
        int y = 0;

        while(col < maxScreenCol && row < maxScreenRow) {

            int[][] mapTileNum = gameM.getMapTileNum();

            int tileNum = mapTileNum[col][row];

            g2.drawImage(gameM.getTileM().getTileIndex(tileNum), x, y, tileSize, tileSize, null);
            col++;
            x += tileSize;

            if(col == maxScreenCol) {
                col = 0;
                x = 0;
                row++;
                y += tileSize;
            }
        }
    }

    /**
     * Affiche le joueur
     * @param g2 Paramètre graphique
     */
    public void drawPlayer(Graphics2D g2) {

        BufferedImage image;

        image = gameM.getPlayer().getImage(gameM.getPlayer().getDirection());

        g2.drawImage(image, gameM.getEntityTabSettings()[0][0], gameM.getEntityTabSettings()[0][1], tileSize, tileSize, null);

    }

    /**
     * Affiche le block
     * @param g2 Paramètre graphique
     */
    public void drawBlock(Graphics2D g2) {
        Entity[] blockTab = gameM.getBlock();

        for(int i = 0; i < blockTab.length; i++) {
            BufferedImage image = blockTab[i].getImage();
            g2.drawImage(image, gameM.getBlockSettings()[i][0], gameM.getBlockSettings()[i][1], tileSize, tileSize, null);
        }
    }

    /**
     * Getter de gameM
     * @return Renvoie le GameManager
     */
    public GameManager getGameM() {
        return gameM;
    }
}
