package controller;

import model.GameManager;
import view.GameFrame;
import view.SelectFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class StartLevelButtonListener implements ActionListener {

    SelectFrame selectF;
    int level;

    /**
     * Constructeur de StartLevelButtonListener
     * @param selectF Classe qui correspond à la page de selection des niveaux
     * @param level Entier qui correspond au niveau choisi
     */
    public StartLevelButtonListener(SelectFrame selectF, int level) {
        this.selectF = selectF;
        this.level = level;
    }

    /**
     * Action réalisée quand on appuie sur le bouton : Lance le niveau selectionné
     * @param e the event to be processed
     */

    @Override
    public void actionPerformed(ActionEvent e) {
        GameManager gameM = new GameManager();
        gameM.setNumLevel(level);
        GameFrame gameF = new GameFrame(gameM);
        gameM.addObserver(gameF);
        selectF.dispose();
    }

}
