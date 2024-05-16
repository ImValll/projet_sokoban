package view;

import controller.MenuButtonListener;
import controller.ResetButtonListener;
import controller.RestartButtonListener;
import model.GameManager;

import javax.swing.*;
import java.awt.*;
import java.util.Observable;
import java.util.Observer;

public class GameFrame extends JFrame implements Observer {

	GamePanel gamepanel;

	/**
	 * Constructeur de GameFrame
	 * @param gM le GameManager
	 */
	public GameFrame(GameManager gM) {

		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //Définit ce qu'il se passe si la fenêtre est fermée
		this.setTitle("SEAU CO BANC"); // Définit le titre de la fenêtre
		this.setResizable(false);

		// Crée un GamePanel (un JPanel) et l'ajoute à la fenêtre
		gamepanel = new GamePanel(gM);
		this.add(gamepanel, BorderLayout.CENTER);

		// Crée un bouton pour recommencer le niveau
		JButton resetButton = new JButton("Recommencer le niveau");
		resetButton.addActionListener(new ResetButtonListener(gamepanel));

		// Crée un bouton pour retourner au niveau 1
		JButton restartButton = new JButton("Retourner au niveau 1");
		restartButton.addActionListener(new RestartButtonListener(gamepanel));

		// Crée un bouton pour retourner au menu
		JButton menuButton = new JButton("Menu");
		menuButton.addActionListener(new MenuButtonListener(this));

		// Crée un JPanel pour contenir le bouton de redémarrage
		JPanel buttonPanel = new JPanel();
		buttonPanel.add(resetButton);
		buttonPanel.add(restartButton);
		buttonPanel.add(menuButton);

		// Ajoute le JPanel contenant le bouton en dessous du GamePanel dans le JFrame
		this.add(buttonPanel, BorderLayout.SOUTH);

		this.pack();  // Place la fenêtre

		this.setLocationRelativeTo(null); // Définit la position relative de la fenêtre sur l'écran
		this.setVisible(true);    // Rend la fenêtre visible

	}

	/**
	 * Ce qu'il se passe quand l'observer est notifié
	 * @param o     the observable object.
	 * @param arg   an argument passed to the {@code notifyObservers}
	 *                 method.
	 */
	@Override
	public void update(Observable o, Object arg) {
		gamepanel.repaint();
	}
}
