package controller;

import model.GameManager;
import view.GameFrame;
import view.GamePanel;
import view.MenuFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuButtonListener implements ActionListener {

	GameFrame gameF;

	public MenuButtonListener(GameFrame gameF) {
		this.gameF = gameF;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		MenuFrame menuF = new MenuFrame();
		gameF.dispose();
	}
}
