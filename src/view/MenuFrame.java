package view;

import controller.MenuButtonListener;
import controller.StartButtonListener;
import model.GameManager;

import javax.swing.*;
import java.awt.*;

public class MenuFrame extends JFrame {

    public MenuFrame() {

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //Définit ce qu'il se passe si la fenêtre est fermée
        this.setTitle("SEAU CO BANC"); // Définit le titre de la fenêtre
        this.setResizable(false);

        // Crée un bouton pour recommencer le niveau
        JButton startButton = new JButton("Commencer à jouer");
        startButton.addActionListener(new StartButtonListener(this));

        // Crée un bouton pour retourner au niveau 1
        JButton selectButton = new JButton("Selectionner un niveau");
        selectButton.addActionListener(new StartButtonListener(this));

        // Crée un JPanel pour contenir le bouton de redémarrage
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(selectButton);

        // Ajoute le JPanel contenant le bouton en dessous du GamePanel dans le JFrame
        this.add(buttonPanel, BorderLayout.SOUTH);

        this.pack();  // Place la fenêtre

        this.setLocationRelativeTo(null); // Définit la position relative de la fenêtre sur l'écran
        this.setVisible(true);    // Rend la fenêtre visible
    }
}
