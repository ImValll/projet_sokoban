package view;

import controller.SelectButtonListener;
import controller.StartButtonListener;
import javax.swing.*;
import java.awt.*;

public class MenuFrame extends JFrame {

    /**
     * Constructeur de MenuFrame
     */

    public MenuFrame() {

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("SEAU CO BANC");
        this.setResizable(false);

        // Création d'un bouton stylisé pour commencer à jouer
        JButton startButton = createStyledButton("Commencer a jouer");
        startButton.addActionListener(new StartButtonListener(this));

        // Création d'un bouton stylisé qui ouvre le menu de sélection des niveaux
        JButton selectButton = createStyledButton("Selectionner un niveau");
        selectButton.addActionListener(new SelectButtonListener(this));

        // Crée un JPanel pour contenir les boutons
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10); // Marge entre les boutons

        // Ajoute les boutons au JPanel
        buttonPanel.add(startButton, gbc);
        buttonPanel.add(selectButton, gbc);

        // Ajoute le JPanel contenant les boutons en dessous du GamePanel dans le JFrame
        this.add(buttonPanel, BorderLayout.CENTER);

        // Définir une taille personnalisée
        int width = 300; // largeur souhaitée
        int height = 300; // hauteur souhaitée
        this.setSize(width, height);

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    /**
     * Creer un bouton stylisé
     * @param text Le texte à afficher sur le bouton
     * @return un JButton avec un style particulier
     */
    // Méthode pour créer un bouton stylisé
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(new Color(51, 153, 255)); // Couleur de fond
        button.setForeground(Color.WHITE); // Couleur du texte
        button.setFont(new Font("Arial", Font.BOLD, 20)); // Police et taille de police
        button.setFocusPainted(false); // Supprime la bordure de focus
        button.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25)); // Ajoute des marges
        button.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Curseur de la main
        return button;
    }
}
