package controller;

import view.GamePanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RestartButtonListener implements ActionListener {

	GamePanel gP;

	public RestartButtonListener(GamePanel gP) {
		this.gP = gP;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		gP.getGameM().setNumLevel(0);
		gP.getGameM().setSettings();
		gP.requestFocus();
	}
}
