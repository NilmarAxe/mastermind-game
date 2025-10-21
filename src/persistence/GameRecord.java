package persistence;

import model.Difficulty;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord {
    private final boolean won;
    private final int attempts;
    private final int score;
    private final Difficulty difficulty;
    private final String aiStrategy;
    private final long timeSeconds;
    private final LocalDateTime timestamp;

    public GameRecord(boolean won, int attempts, int score, Difficulty difficulty,
                      String aiStrategy, long timeSeconds) {
        this.won = won;
        this.attempts = attempts;
        this.score = score;
        this.difficulty = difficulty;
        this.aiStrategy = aiStrategy;
        this.timeSeconds = timeSeconds;
        this.timestamp = LocalDateTime.now();
    }

    public GameRecord(boolean won, int attempts, int score, String difficulty,
                      String aiStrategy, long timeSeconds, String timestamp) {
        this.won = won;
        this.attempts = attempts;
        this.score = score;
        this.difficulty = Difficulty.valueOf(difficulty);
        this.aiStrategy = aiStrategy;
        this.timeSeconds = timeSeconds;
        this.timestamp = LocalDateTime.parse(timestamp, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
    }

    public boolean isWon() {
        return won;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getScore() {
        return score;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public String getAiStrategy() {
        return aiStrategy;
    }

    public long getTimeSeconds() {
        return timeSeconds;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String toCSV() {
        return String.format("%s,%d,%d,%s,%s,%d,%s",
                won, attempts, score, difficulty.name(), aiStrategy, timeSeconds,
                timestamp.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Attempts: %d | Score: %d | %s vs %s | %ds",
                timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                won ? "WIN" : "LOSS",
                attempts,
                score,
                difficulty.name(),
                aiStrategy,
                timeSeconds);
    }
}
