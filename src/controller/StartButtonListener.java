package controller;

import model.GameManager;
import view.GameFrame;
import view.GamePanel;
import view.MenuFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StartButtonListener implements ActionListener {

    MenuFrame menuF;

    public StartButtonListener(MenuFrame menuF) {
        this.menuF = menuF;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        GameManager gameM = new GameManager();
        GameFrame gameF = new GameFrame(gameM);
        gameM.addObserver(gameF);
        menuF.dispose();
    }
}

