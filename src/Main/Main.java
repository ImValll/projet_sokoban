package Main;

import controller.MenuButtonListener;
import controller.ResetButtonListener;
import controller.RestartButtonListener;
import view.GamePanel;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame();   // La fenêtre
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //Définit ce qu'il se passe si la fenêtre est fermée
        window.setTitle("SEAU CO BANC"); // Définit le titre de la fenêtre

        // Crée un GamePanel (un JPanel) et l'ajoute à la fenêtre
        GamePanel gamepanel = new GamePanel();
        window.add(gamepanel, BorderLayout.CENTER);

        // Crée un bouton pour recommencer le niveau
        JButton resetButton = new JButton("Recommencer le niveau");
        resetButton.addActionListener(new ResetButtonListener(gamepanel));

        // Crée un bouton pour retourner au niveau 1
        JButton restartButton = new JButton("Retourner au niveau 1");
        restartButton.addActionListener(new RestartButtonListener(gamepanel));

        // Crée un bouton pour retourner au menu
        JButton menuButton = new JButton("Menu");
        menuButton.addActionListener(new MenuButtonListener());

        // Crée un JPanel pour contenir le bouton de redémarrage
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(resetButton);
        buttonPanel.add(restartButton);
        buttonPanel.add(menuButton);

        // Ajoute le JPanel contenant le bouton en dessous du GamePanel dans le JFrame
        window.add(buttonPanel, BorderLayout.SOUTH);

        window.pack();  // Place la fenêtre

        window.setLocationRelativeTo(null); // Définit la position relative de la fenêtre sur l'écran
        window.setVisible(true);    // Rend la fenêtre visible

        gamepanel.startGameTimer();        // Démarre le thread pour le rafraichissement
    }
}