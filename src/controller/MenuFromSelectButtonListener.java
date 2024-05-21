package controller;

import view.MenuFrame;
import view.SelectFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class MenuFromSelectButtonListener implements ActionListener {

    SelectFrame selectF;

    public MenuFromSelectButtonListener(SelectFrame selectF) { this.selectF = selectF;}

    @Override
    public void actionPerformed(ActionEvent e) {
        MenuFrame menuF = new MenuFrame();
        selectF.dispose();
    }
}
