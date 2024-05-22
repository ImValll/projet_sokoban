package controller;

import model.GameManager;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    GameManager gM;
    private boolean upPressed, downPressed, leftPressed, rightPressed; // Booléen qui gère si les cases pour les mouvements sont appuyées

    /**
     * Constructeur de KeyHandler
     * @param gM Le jeu pouvoir l'appeler lorsqu'une touche est cliquée
     */
    public KeyHandler(GameManager gM) {
        this.gM = gM;
    }

    /**
     * Si une case est tapée
     * @param e the event to be processed
     */
    @Override
    public void keyTyped(KeyEvent e) {
    }

    /**
     * Si une case est appuyée, récupère la case et update le booléen si c'est une touche de mouvement
     * @param e the event to be processed
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_Z || code == KeyEvent.VK_UP) {
            gM.refresh("up");
        }
        if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
            gM.refresh("down");
        }
        if(code == KeyEvent.VK_Q || code == KeyEvent.VK_LEFT) {
            gM.refresh("left");
        }
        if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) {
            gM.refresh("right");
        }
    }

    /**
     * Si une case est relachée, récupère la case et update le booléen si c'est une touche de mouvement
     * @param e the event to be processed
     */
    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_Z || code == KeyEvent.VK_UP) {
            gM.refresh("static");
        }
        if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
            gM.refresh("static");
        }
        if(code == KeyEvent.VK_Q || code == KeyEvent.VK_LEFT) {
            gM.refresh("static");
        }
        if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) {
            gM.refresh("static");
        }
    }

    /**
     * Getter de la variable qui gère si la touche pour monter est appuyée
     * @return Renvoie le booleéen qui gère si la case pour monter est appuyée
     */
    public boolean isUpPressed() {
        return upPressed;
    }

    /**
     * Getter de la variable qui gère si la touche pour descendre est appuyée
     * @return Renvoie le booleéen qui gère si la case pour descendre est appuyée
     */
    public boolean isDownPressed() {
        return downPressed;
    }

    /**
     * Getter de la variable qui gère si la touche pour aller à gauche est appuyée
     * @return Renvoie le booleéen qui gère si la case pour aller à gauche est appuyée
     */
    public boolean isLeftPressed() {
        return leftPressed;
    }

    /**
     * Getter de la variable qui gère si la touche pour aller à droite est appuyée
     * @return Renvoie le booleéen qui gère si la case pour aller à droite est appuyée
     */
    public boolean isRightPressed() {
        return rightPressed;
    }
}
