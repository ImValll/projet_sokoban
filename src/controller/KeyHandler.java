package controller;

import model.GameManager;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    GameManager gM;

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
     * Si une case est appuyée, récupère la case et appelle la fonction refresh avec la bonne direction si une case de mouvement est appuyée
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
     * Si une case est relachée, récupère la case et appelle la fonction refresh avec la direction static si une case de mouvement est relachée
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
}
