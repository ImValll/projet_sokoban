package controller;

import view.GameFrame;
import view.MenuFrame;
import view.SelectFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SelectButtonListener implements ActionListener {

    MenuFrame menuF;

    /**
     * Constructeur de SelectButtonListener
     * @param menuF Classe qui correspond à la page du menu principal du jeu
     */

    public SelectButtonListener(MenuFrame menuF) {
        this.menuF = menuF;
    }

    /**
     * Action réalisée quand le bouton est cliqué : Ouvre le menu de selection des niveaux depuis le menu prinicpal
     * @param e the event to be processed
     */

    @Override
    public void actionPerformed(ActionEvent e) {
        SelectFrame SelectF = new SelectFrame();
        menuF.dispose();
    }
}
