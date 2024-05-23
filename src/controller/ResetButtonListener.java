package controller;

import view.GamePanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ResetButtonListener implements ActionListener {

	GamePanel gP;

	/**
	 * Constructeur de ResetButtonListener
	 * @param gP Le panel du jeu pour reset et rappeler le focus
	 */
	public ResetButtonListener(GamePanel gP) {
		this.gP = gP;
	}

	/**
	 * Ce qu'il se passe quand le bouton est cliqué : Reinitialise le niveau
	 * @param e the event to be processed
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		gP.getGameM().setSettings();
		gP.requestFocus();
	}
}
