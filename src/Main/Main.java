package Main;

import view.GamePanel;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame();   // La fenêtre
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //Définit ce qu'il se passe si la fenêtre est fermée
        window.setTitle("SEAU CO BANC"); // Définit le titre de la fenêtre

        // Crée un GamePanel (un JPanel) et l'ajoute à la fenêtre
        GamePanel gamepanel = new GamePanel();
        window.add(gamepanel);

        window.pack();  // Place la fenêtre

        window.setLocationRelativeTo(null); // Définit la position relative de la fenêtre sur l'écran
        window.setVisible(true);    // Rend la fenêtre visible

        gamepanel.startGameThread();        // Démarre le thread pour le rafraichissement
    }
}