package model.tiles;

import java.awt.image.BufferedImage;

public class Tile {

    protected BufferedImage image;
    protected boolean collision = false;
    protected boolean finish = false;
    protected boolean exit = false;

    public boolean isCollision() {
        return collision;
    }

    public BufferedImage getImage() {
        return image;
    }

    public boolean isExit() {
        return exit;
    }
}
