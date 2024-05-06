package view;

import controller.KeyHandler;
import model.GameManager;
import model.entity.Block;
import model.entity.Entity;
import model.entity.Player;
import model.CollisionChecker;
import model.tiles.TileManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Observable;
import java.util.Observer;

public class GamePanel extends JPanel {

    // SCREEN SETTINGS
    private final int originalTilesSize = 32;   //16x16 tile
    private final int scale = 2;                // Multiplicateur de la taille pour l'affichage

    private final int tileSize = originalTilesSize * scale; // 48x48 tile
    private final int maxScreenCol = 16;        // Nombre de colonnes
    private final int maxScreenRow = 12;        // Nombre de lignes
    private final int screenWidth = tileSize * maxScreenCol; // 796 pixels
    private final int screenHeight = tileSize * maxScreenRow; // 576 pixels

    //FPS
    private int FPS = 60;

    private GameManager gameM;
    private KeyHandler keyH;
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

        keyH = new KeyHandler(gameM);

        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }


//    /**
//     * Démarre le timer qui va servir au rafraichissement de l'affichage
//     */
//    public void startGameTimer() {
//        Timer timer = new Timer(16, new ActionListener() {
//
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                repaint();
//            }
//        });
//        timer.start();
//    }


    /**
     * Ce qu'il se passe quand le thread tourne
     */

//    @Override
//    public void run() {
//        double drawInterval = 1000000000/FPS; // 0.01666 seconds
//        //double drawInterval = 1000000000/2; //0.5 seconds
//        double nextDrawTime = System.nanoTime() + drawInterval;
//
//        while(gameThread != null) {
//
//            //gameM.update(keyH.isUpPressed(), keyH.isDownPressed(), keyH.isLeftPressed(), keyH.isRightPressed());
//
//            repaint();
//
//            try {
//                double remainingTime = nextDrawTime - System.nanoTime();
//                remainingTime = remainingTime/1000000;
//
//                if(remainingTime < 0) {
//                    remainingTime = 0;
//                }
//
//                Thread.sleep((long) remainingTime);
//
//                nextDrawTime += drawInterval;
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
//    }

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

            int mapTileNum[][] = gameM.getMapTileNum();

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
