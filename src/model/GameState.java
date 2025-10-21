package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameState {
    private final Code secretCode;
    private final List<Code> guessHistory;
    private final List<Feedback> feedbackHistory;
    private final int maxAttempts;
    private final Difficulty difficulty;
    private boolean gameOver;
    private boolean playerWon;
    private final long startTime;
    private long endTime;

    public GameState(Code secretCode, int maxAttempts, Difficulty difficulty) {
        if (secretCode == null) {
            throw new IllegalArgumentException("Secret code cannot be null");
        }
        if (maxAttempts <= 0) {
            throw new IllegalArgumentException("Max attempts must be positive");
        }
        this.secretCode = secretCode;
        this.maxAttempts = maxAttempts;
        this.difficulty = difficulty != null ? difficulty : Difficulty.MEDIUM;
        this.guessHistory = new ArrayList<>();
        this.feedbackHistory = new ArrayList<>();
        this.gameOver = false;
        this.playerWon = false;
        this.startTime = System.currentTimeMillis();
    }

    public Feedback submitGuess(Code guess) {
        if (gameOver) {
            throw new IllegalStateException("Game is already over");
        }
        if (guess == null) {
            throw new IllegalArgumentException("Guess cannot be null");
        }

        Feedback feedback = secretCode.compare(guess);
        guessHistory.add(guess);
        feedbackHistory.add(feedback);

        if (feedback.isWin(secretCode.getLength())) {
            gameOver = true;
            playerWon = true;
            endTime = System.currentTimeMillis();
        } else if (guessHistory.size() >= maxAttempts) {
            gameOver = true;
            playerWon = false;
            endTime = System.currentTimeMillis();
        }

        return feedback;
    }

    public Code getSecretCode() {
        return secretCode;
    }

    public List<Code> getGuessHistory() {
        return Collections.unmodifiableList(guessHistory);
    }

    public List<Feedback> getFeedbackHistory() {
        return Collections.unmodifiableList(feedbackHistory);
    }

    public int getRemainingAttempts() {
        return maxAttempts - guessHistory.size();
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isPlayerWon() {
        return playerWon;
    }

    public int getAttemptsUsed() {
        return guessHistory.size();
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public long getElapsedTimeSeconds() {
        long end = gameOver ? endTime : System.currentTimeMillis();
        return (end - startTime) / 1000;
    }

    public int calculateScore() {
        if (!playerWon) return 0;

        int baseScore = 1000;
        int attemptPenalty = guessHistory.size() * 50;
        int timePenalty = (int)(getElapsedTimeSeconds() * 2);
        int difficultyBonus = difficulty.getScoreMultiplier() * 100;

        return Math.max(0, baseScore - attemptPenalty - timePenalty + difficultyBonus);
    }
}