package view;

import controller.KeyHandler;
import model.entity.Block;
import model.entity.Player;
import model.CollisionChecker;
import model.tiles.TileManager;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class GamePanel extends JPanel implements Runnable {
    // SCREEN SETTINGS
    private final int originalTilesSize = 32; //16x16 tile
    private final int scale = 2;

    private final int tileSize = originalTilesSize * scale; // 48x48 tile
    private final int maxScreenCol = 16;
    private final int maxScreenRow = 12;
    private final int screenWidth = tileSize * maxScreenCol; // 796 pixels
    private final int screenHeight = tileSize * maxScreenRow; // 576 pixels

    //FPS
    private int FPS = 60;

    private TileManager tileM = new TileManager();
    private KeyHandler keyH = new KeyHandler();
    private Thread gameThread;
    private CollisionChecker cChecker = new CollisionChecker();
    private Player player = new Player();
    private Block block = new Block();
    private int entityTab[][];
    private int mapTileNum[][];
    private int entityMap[][];
    private int nbrEntity;

    private int numLevel;

    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);

        this.numLevel = 0;
        setSettings();
    }

    public void setSettings() {
        if(numLevel == 0) {
            entityMap = getSettings("/maps/level01Entity.txt");
            mapTileNum = tileM.loadMap("/maps/level01.txt", maxScreenCol, maxScreenRow);
        }
        entityTab = new int[nbrEntity][3];


        for(int i = 0; i < nbrEntity; i++) {
            entityTab[i][0] = entityMap[i][1] * tileSize;
            entityTab[i][1] = entityMap[i][2] * tileSize;
            entityTab[i][2] = entityMap[i][3];
        }
        player.setDefaultValues(20, 42, 20, 15);
        block.setDefaultValues(0, 0, tileSize, tileSize);
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    public int[][] getSettings(String filePath) {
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

            int entityMap[][] = new int[nbrLine][4];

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
            nbrEntity = entityMap.length;
            return entityMap;
        }catch(Exception e) {
            int entityMap[][] = new int[0][0];
            return entityMap;
        }
    }


    @Override
    public void run() {
        double drawInterval = 1000000000/FPS; // 0.01666 seconds
        //double drawInterval = 1000000000/2; //0.5 seconds
        double nextDrawTime = System.nanoTime() + drawInterval;

        while(gameThread != null) {

            update();

            repaint();

            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime = remainingTime/1000000;

                if(remainingTime < 0) {
                    remainingTime = 0;
                }

                Thread.sleep((long) remainingTime);

                nextDrawTime += drawInterval;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
    public void update() {
        updatePlayer();
    }
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D)g;
        drawTiles(g2);
        drawPlayer(g2);
        drawBlock(g2);
        g2.dispose();
    }

    public void drawTiles(Graphics2D g2) {

        int col = 0;
        int row = 0;
        int x = 0;
        int y = 0;

        while(col < maxScreenCol && row < maxScreenRow) {

            int tileNum = mapTileNum[col][row];

            g2.drawImage(tileM.getTileIndex(tileNum), x, y, tileSize, tileSize, null);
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

    public void drawPlayer(Graphics2D g2) {

        BufferedImage image = null;

        if(keyH.isUpPressed()) {
                image = player.getImage("up");
        }
        else if(keyH.isDownPressed()) {
            image = player.getImage("down");
        }
        else if(keyH.isLeftPressed()) {
            image = player.getImage("left");
        }
        else if(keyH.isRightPressed()) {
            image = player.getImage("right");
        }
        else {
            image = player.getImage("static");
        }

        g2.drawImage(image, entityTab[0][0], entityTab[0][1], tileSize, tileSize, null);

    }

    public void drawBlock(Graphics2D g2) {
        BufferedImage image = block.getImage();
        g2.drawImage(image, entityTab[1][0], entityTab[1][1], tileSize, tileSize, null);
    }


    public void updatePlayer() {

        if(keyH.isUpPressed() || keyH.isDownPressed() || keyH.isLeftPressed() || keyH.isRightPressed()) {

            if(keyH.isUpPressed()) {
                player.setDirection("up");
            }
            else if(keyH.isDownPressed()) {
                player.setDirection("down");
            }
            else if(keyH.isLeftPressed()) {
                player.setDirection("left");
            }
            else if(keyH.isRightPressed()) {
                player.setDirection("right");
            }

            //CHECK TILE COLLISION
            boolean collisionOn;
            collisionOn = cChecker.checkTile(player, entityTab[0], tileSize, tileM, mapTileNum);

            if(collisionOn == false) {
                int playerLeftWorldX = (entityTab[0][0] + player.getSolidArea().x);
                int playerRightWorldX = (entityTab[0][0] + player.getSolidArea().x + player.getSolidArea().width);
                int playerTopWorldY = (entityTab[0][1] + player.getSolidArea().y);
                int playerBottomWorldY = (entityTab[0][1] + player.getSolidArea().y + player.getSolidArea().height);

                switch(player.getDirection()) {
                    case "up":

                        if((playerTopWorldY - entityTab[0][2] > entityTab[1][1] &&
                                playerTopWorldY - entityTab[0][2] < entityTab[1][1] + tileSize &&
                                playerLeftWorldX > entityTab[1][0] &&
                                playerLeftWorldX < entityTab[1][0] + tileSize) ||
                                (playerTopWorldY - entityTab[0][2] > entityTab[1][1] &&
                                playerTopWorldY - entityTab[0][2] < entityTab[1][1] + tileSize &&
                                playerRightWorldX > entityTab[1][0] &&
                                playerRightWorldX < entityTab[1][0] + tileSize)) {
                            if(!cChecker.checkBlock(block, entityTab[1], tileSize, tileM, mapTileNum, player.getDirection())) {
                                entityTab[0][1] -= entityTab[0][2];
                                entityTab[1][1] -= entityTab[1][2];
                            }
                        }
                        else {
                            entityTab[0][1] -= entityTab[0][2];
                        }
                        break;
                    case "down":

                        if((playerBottomWorldY + entityTab[0][2] > entityTab[1][1] &&
                                playerBottomWorldY + entityTab[0][2] < entityTab[1][1] + tileSize &&
                                playerLeftWorldX > entityTab[1][0] &&
                                playerLeftWorldX < entityTab[1][0] + tileSize) ||
                                (playerBottomWorldY + entityTab[0][2] > entityTab[1][1] &&
                                playerBottomWorldY + entityTab[0][2] < entityTab[1][1] + tileSize &&
                                playerRightWorldX > entityTab[1][0] &&
                                playerRightWorldX < entityTab[1][0] + tileSize)) {
                            if(!cChecker.checkBlock(block, entityTab[1], tileSize, tileM, mapTileNum, player.getDirection())) {
                                entityTab[0][1] += entityTab[0][2];
                                entityTab[1][1] += entityTab[1][2];
                            }
                        }
                        else {
                            entityTab[0][1] += entityTab[0][2];
                        }

                        break;
                    case "left":

                        if((playerTopWorldY > entityTab[1][1] &&
                                playerTopWorldY < entityTab[1][1] + tileSize &&
                                playerLeftWorldX - entityTab[0][2] > entityTab[1][0] &&
                                playerLeftWorldX - entityTab[0][2] < entityTab[1][0] + tileSize) ||
                                (playerBottomWorldY > entityTab[1][1] &&
                                playerBottomWorldY < entityTab[1][1] + tileSize &&
                                playerLeftWorldX - entityTab[0][2] > entityTab[1][0] &&
                                playerLeftWorldX - entityTab[0][2] < entityTab[1][0] + tileSize)) {
                            if(!cChecker.checkBlock(block, entityTab[1], tileSize, tileM, mapTileNum, player.getDirection())) {
                                entityTab[0][0] -= entityTab[0][2];
                                entityTab[1][0] -= entityTab[1][2];
                            }
                        }
                        else {
                            entityTab[0][0] -= entityTab[0][2];
                        }

                        break;
                    case "right":

                        if((playerTopWorldY > entityTab[1][1] &&
                                playerTopWorldY < entityTab[1][1] + tileSize &&
                                playerRightWorldX + entityTab[0][2] > entityTab[1][0] &&
                                playerRightWorldX + entityTab[0][2] < entityTab[1][0] + tileSize) ||
                                (playerBottomWorldY > entityTab[1][1] &&
                                playerBottomWorldY < entityTab[1][1] + tileSize &&
                                playerRightWorldX + entityTab[0][2] > entityTab[1][0] &&
                                playerRightWorldX + entityTab[0][2] < entityTab[1][0] + tileSize)) {
                            if(!cChecker.checkBlock(block, entityTab[1], tileSize, tileM, mapTileNum, player.getDirection())) {
                                entityTab[0][0]  += entityTab[0][2];
                                entityTab[1][0] += entityTab[1][2];
                            }
                        }
                        else {
                            entityTab[0][0]  += entityTab[0][2];
                        }

                        break;
                }
            }


            player.setSpriteCounter(player.getSpriteCounter() + 1);
            if(player.getSpriteCounter() > 12) {
                if(player.getSpriteNum() != 4) {
                    player.setSpriteNum(player.getSpriteNum() + 1);
                }
                else {
                    player.setSpriteNum(1);
                }
                player.setSpriteCounter(0);
            }
        }
        else {
            player.setDirection("static");
        }
    }

    public CollisionChecker getcChecker() {
        return cChecker;
    }

    public int getTileSize() {
        return tileSize;
    }

    public int getMaxScreenCol() {
        return maxScreenCol;
    }

    public int getMaxScreenRow() {
        return maxScreenRow;
    }

    public TileManager getTileM() {
        return tileM;
    }
}
