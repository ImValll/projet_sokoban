package controller;

import view.GamePanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RestartButtonListener implements ActionListener {

	GamePanel gP;

	/**
	 * Constructeur de RestartButtonListener
	 * @param gP Le panel du jeu pour restart et rappeler le focus
	 */
	public RestartButtonListener(GamePanel gP) {
		this.gP = gP;
	}

	/**
	 * Ce qu'il se passe quand le bouton est cliqué : recommence au niveau 1
	 * @param e the event to be processed
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		gP.getGameM().setNumLevel(0);
		gP.getGameM().setSettings();
		gP.requestFocus();
	}
}
