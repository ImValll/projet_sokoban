package controller;

import model.GameManager;
import view.GameFrame;
import view.GamePanel;
import view.MenuFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartButtonListener implements ActionListener {

    MenuFrame menuF;

    /**
     * Constructeur de StartButtonListener
     * @param menuF Classe qui correspond à la page du menu principal du jeu
     */

    public StartButtonListener(MenuFrame menuF) {
        this.menuF = menuF;
    }

    /**
     * Action réalisée quand le bouton est cliqué : Lance le jeu depuis le menu principal
     * @param e the event to be processed
     */

    @Override
    public void actionPerformed(ActionEvent e) {
        GameManager gameM = new GameManager();
        GameFrame gameF = new GameFrame(gameM);
        gameM.addObserver(gameF);
        menuF.dispose();
    }
}

