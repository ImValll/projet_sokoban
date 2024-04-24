package controller;

import view.GamePanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ResetButtonListener implements ActionListener {

	GamePanel gP;

	public ResetButtonListener(GamePanel gP) {
		this.gP = gP;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		gP.getGameM().setSettings();
		gP.requestFocus();
	}
}
