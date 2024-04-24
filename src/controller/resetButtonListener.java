package controller;

import model.GameManager;
import view.GamePanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class resetButtonListener implements ActionListener {

	GamePanel gP;

	public resetButtonListener(GamePanel gP) {
		this.gP = gP;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		gP.getGameM().setSettings();
		gP.requestFocus();
	}
}
