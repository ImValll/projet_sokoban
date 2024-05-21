package controller;

import model.GameManager;
import view.GameFrame;
import view.SelectFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class StartLevelButtonListener implements ActionListener {

    SelectFrame selectF;
    int level;
    public StartLevelButtonListener(SelectFrame selectF, int level) {
        this.selectF = selectF;
        this.level = level;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        GameManager gameM = new GameManager();
        gameM.setlevel(level);
        GameFrame gameF = new GameFrame(gameM);
        gameM.addObserver(gameF);
        selectF.dispose();
    }

}
