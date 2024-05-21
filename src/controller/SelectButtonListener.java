package controller;

import view.GameFrame;
import view.MenuFrame;
import view.SelectFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SelectButtonListener implements ActionListener {

    MenuFrame menuF;

    public SelectButtonListener(MenuFrame menuF) {
        this.menuF = menuF;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        SelectFrame SelectF = new SelectFrame();
        menuF.dispose();
    }
}
