package game;

import ai.*;
import model.*;
import ui.ConsoleUI;
import persistence.StatisticsManager;
import persistence.GameRecord;

public class GameController {
    private final ConsoleUI ui;
    private final StatisticsManager statsManager;
    private GameState gameState;
    private AIStrategy aiStrategy;
    private Difficulty currentDifficulty;

    public GameController(ConsoleUI ui, StatisticsManager statsManager) {
        this.ui = ui;
        this.statsManager = statsManager;
    }

    public void start() {
        ui.displayWelcome();
        statsManager.displayOverallStatistics(ui);

        boolean playAgain = true;
        while (playAgain) {
            initializeGame();
            playGame();
            playAgain = ui.askPlayAgain();
        }

        ui.displayGoodbye();
        statsManager.displayOverallStatistics(ui);
    }

    private void initializeGame() {
        currentDifficulty = ui.getDifficultyChoice();
        ui.displayDifficultyInfo(currentDifficulty);

        ui.displayStrategies();
        int strategyChoice = ui.getStrategyChoice();

        aiStrategy = createStrategy(strategyChoice);
        ui.displayStrategyInfo(aiStrategy);

        Code secretCode = new Code(currentDifficulty.getCodeLength(),
                currentDifficulty.getNumColors());
        secretCode.generateRandom();

        gameState = new GameState(secretCode, currentDifficulty.getMaxAttempts(), currentDifficulty);

        ui.displayGameRules(currentDifficulty);
    }

    private AIStrategy createStrategy(int choice) {
        switch (choice) {
            case 1: return new HonestStrategy();
            case 2: return new DeceptiveStrategy(0.25);
            case 3: return new AdaptiveDeceptiveStrategy();
            default: return new HonestStrategy();
        }
    }

    private void playGame() {
        while (!gameState.isGameOver()) {
            ui.displayAttemptNumber(gameState.getAttemptsUsed() + 1,
                    currentDifficulty.getMaxAttempts());

            Code guess = ui.getPlayerGuess(currentDifficulty.getCodeLength(),
                    currentDifficulty.getNumColors());

            Feedback feedback = aiStrategy.provideFeedback(
                    guess,
                    gameState.getSecretCode(),
                    gameState.getGuessHistory()
            );

            gameState.submitGuess(guess);

            ui.displayFeedback(guess, feedback);
            ui.displayHistory(gameState.getGuessHistory(), gameState.getFeedbackHistory());
        }

        displayGameResult();
        saveGameRecord();
    }

    private void displayGameResult() {
        if (gameState.isPlayerWon()) {
            int score = gameState.calculateScore();
            ui.displayVictory(gameState.getAttemptsUsed(), score);
        } else {
            ui.displayDefeat(gameState.getSecretCode());
        }

        ui.displayStrategyReveal(aiStrategy);
        analyzePlayerPerformance();
    }

    private void analyzePlayerPerformance() {
        PerformanceAnalyzer analyzer = new PerformanceAnalyzer(gameState, aiStrategy);
        String analysis = analyzer.analyze();
        ui.displayAnalysis(analysis);
    }

    private void saveGameRecord() {
        GameRecord record = new GameRecord(
                gameState.isPlayerWon(),
                gameState.getAttemptsUsed(),
                gameState.calculateScore(),
                currentDifficulty,
                aiStrategy.getStrategyName(),
                gameState.getElapsedTimeSeconds()
        );

        statsManager.addRecord(record);
        statsManager.saveStatistics();
    }
}