package Main;

import controller.resetButtonListener;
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
        JButton restartButton = new JButton("Recommencer le niveau");
        restartButton.addActionListener(new resetButtonListener(gamepanel));

        // Crée un JPanel pour contenir le bouton de redémarrage
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(restartButton);

        // Ajoute le JPanel contenant le bouton en dessous du GamePanel dans le JFrame
        window.add(buttonPanel, BorderLayout.SOUTH);

        window.pack();  // Place la fenêtre

        window.setLocationRelativeTo(null); // Définit la position relative de la fenêtre sur l'écran
        window.setVisible(true);    // Rend la fenêtre visible

        gamepanel.startGameTimer();        // Démarre le thread pour le rafraichissement
    }
}