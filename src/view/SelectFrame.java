package view;

import controller.*;

import javax.swing.*;
import java.awt.*;

public class SelectFrame extends JFrame {
    /**
     * Constructeur de SelectFrame
     */
    public SelectFrame() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //Définit ce qu'il se passe si la fenêtre est fermée
        this.setTitle("SEAU C.O. BANC"); // Définit le titre de la fenêtre
        this.setResizable(false);

        // Crée des boutons stylisés pour les différents niveaux
        JButton premierNiveau = createStyledButton("Niveau 1");
        premierNiveau.addActionListener(new StartLevelButtonListener(this, 0));

        JButton deuxiemeNiveau = createStyledButton("Niveau 2");
        deuxiemeNiveau.addActionListener(new StartLevelButtonListener(this, 1));

        JButton troisiemeNiveau = createStyledButton("Niveau 3");
        troisiemeNiveau.addActionListener(new StartLevelButtonListener(this, 2));

        JButton quatriemeNiveau = createStyledButton("Niveau 4");
        quatriemeNiveau.addActionListener(new StartLevelButtonListener(this, 3));

        JButton cinquiemeNiveau = createStyledButton("Niveau 5");
        cinquiemeNiveau.addActionListener(new StartLevelButtonListener(this, 4));

        JButton sixiemeNiveau = createStyledButton("Niveau 6");
        sixiemeNiveau.addActionListener(new StartLevelButtonListener(this, 5));

        // Crée un bouton de retour stylisé
        JButton retour = createStyledButton("Retour");
        retour.addActionListener(new MenuFromSelectButtonListener(this));

        // Crée un JPanel pour contenir les boutons de lancement de chaque niveau
        JPanel levelButtonPanel = new JPanel();
        levelButtonPanel.setLayout(new BoxLayout(levelButtonPanel, BoxLayout.X_AXIS));
        levelButtonPanel.add(premierNiveau);
        levelButtonPanel.add(Box.createHorizontalStrut(10)); // Ajoute un espace horizontal de 10 pixels
        levelButtonPanel.add(deuxiemeNiveau);
        levelButtonPanel.add(Box.createHorizontalStrut(10)); // Ajoute un espace horizontal de 10 pixels
        levelButtonPanel.add(troisiemeNiveau);
        levelButtonPanel.add(Box.createHorizontalStrut(10)); // Ajoute un espace horizontal de 10 pixels
        levelButtonPanel.add(quatriemeNiveau);
        levelButtonPanel.add(Box.createHorizontalStrut(10)); // Ajoute un espace horizontal de 10 pixels
        levelButtonPanel.add(cinquiemeNiveau);
        levelButtonPanel.add(Box.createHorizontalStrut(10)); // Ajoute un espace horizontal de 10 pixels
        levelButtonPanel.add(sixiemeNiveau);

        // Création d'un JPanel pour contenir le bouton de retour
        JPanel returnButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        returnButtonPanel.add(retour);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(levelButtonPanel, BorderLayout.CENTER);
        mainPanel.add(returnButtonPanel, BorderLayout.SOUTH);

        this.add(mainPanel);

        this.pack();  // Place la fenêtre

        this.setLocationRelativeTo(null); // Définit la position relative de la fenêtre sur l'écran
        this.setVisible(true);    // Rend la fenêtre visible
    }

    /**
     * Creer un bouton stylisé
     * @param text Le texte à afficher sur le bouton
     * @return un JButton avec un style particulier
     */
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(51, 153, 255)); // Couleur de fond
        button.setForeground(Color.WHITE); // Couleur du texte
        button.setFont(new Font("Arial", Font.BOLD, 16)); // Police et taille de police
        button.setFocusPainted(false); // Supprime la bordure de focus
        button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25)); // Ajoute des marges
        button.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Curseur de la main
        return button;
    }
}
