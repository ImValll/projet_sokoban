package view;

import controller.*;

import javax.swing.*;
import java.awt.*;

public class SelectFrame extends JFrame {
    MenuFrame menuframe;
    GameFrame gameframe;
    public SelectFrame() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //Définit ce qu'il se passe si la fenêtre est fermée
        this.setTitle("SEAU CO BANC"); // Définit le titre de la fenêtre
        this.setResizable(false);

        // Crée un bouton pour commencer à jouer
        JButton premierNiveau = new JButton("Niveau 1");
        premierNiveau.addActionListener(new StartLevelButtonListener(this,0));

        JButton deuxiemeNiveau = new JButton("Niveau 2");
        deuxiemeNiveau.addActionListener(new StartLevelButtonListener(this,1));

        JButton troisiemeNiveau = new JButton("Niveau 3");
        troisiemeNiveau.addActionListener(new StartLevelButtonListener(this,2));

        JButton quatriemeNiveau = new JButton("Niveau 4");
        quatriemeNiveau.addActionListener(new StartLevelButtonListener(this,3));

        JButton cinquiemeNiveau = new JButton("Niveau 5");
        cinquiemeNiveau.addActionListener(new StartLevelButtonListener(this,4));

        JButton retour = new JButton("Retour");
        retour.addActionListener(new MenuFromSelectButtonListener(this));

        // Crée un JPanel pour contenir le bouton de redémarrage
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(premierNiveau);
        buttonPanel.add(deuxiemeNiveau);
        buttonPanel.add(troisiemeNiveau);
        buttonPanel.add(quatriemeNiveau);
        buttonPanel.add(cinquiemeNiveau);
        buttonPanel.add(retour);

        // Ajoute le JPanel contenant le bouton en dessous du GamePanel dans le JFrame
        this.add(buttonPanel, BorderLayout.SOUTH);

        this.pack();  // Place la fenêtre

        this.setLocationRelativeTo(null); // Définit la position relative de la fenêtre sur l'écran
        this.setVisible(true);    // Rend la fenêtre visible
    }
}
