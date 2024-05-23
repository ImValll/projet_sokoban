package controller;

import view.MenuFrame;
import view.SelectFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class MenuFromSelectButtonListener implements ActionListener {

    SelectFrame selectF;

    /**
     * Constructeur de MenuFromSelectButtonListener
     * @param selectF Classe qui correspond à la page de selection des niveaux
     */
    public MenuFromSelectButtonListener(SelectFrame selectF) { this.selectF = selectF;}

    /**
     * Action réalisée quand le bouton est cliqué : ici retourne au menu principal depuis le menu de séléction des niveaux
     * @param e the event to be processed
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        MenuFrame menuF = new MenuFrame();
        selectF.dispose();
    }
}
