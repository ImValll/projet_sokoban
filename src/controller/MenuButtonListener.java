package controller;

import view.GameFrame;
import view.MenuFrame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuButtonListener implements ActionListener {

	GameFrame gameF;

	/**
	 * Constructeur de MenuButtonListener
	 * @param gameF Classe qui correspond à la page qui contient le jeu
	 */

	public MenuButtonListener(GameFrame gameF) {
		this.gameF = gameF;
	}

	/**
	 * Action réalisée quand le bouton est cliqué : retour au menu depuis le jeu
	 * @param e the event to be processed
	 */

	@Override
	public void actionPerformed(ActionEvent e) {
		MenuFrame menuF = new MenuFrame();
		gameF.dispose();
	}
}
