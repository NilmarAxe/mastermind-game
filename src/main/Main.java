package main;

import game.GameController;
import ui.ConsoleUI;
import persistence.StatisticsManager;

public class Main {
    public static void main(String[] args) {
        StatisticsManager statsManager = new StatisticsManager();
        ConsoleUI ui = new ConsoleUI();
        GameController controller = new GameController(ui, statsManager);
        controller.start();
    }
}