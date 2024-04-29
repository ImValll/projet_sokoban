package Main;

import controller.MenuButtonListener;
import controller.ResetButtonListener;
import controller.RestartButtonListener;
import model.GameManager;
import view.GameFrame;
import view.GamePanel;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        GameManager gameM = new GameManager();
        GameFrame gameF = new GameFrame(gameM);
        gameM.addObserver(gameF);

//        gamepanel.startGameTimer();        // Démarre le thread pour le rafraichissement
    }
}