package persistence;

import model.Difficulty;
import ui.ConsoleUI;
import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StatisticsManager {
    private final List<GameRecord> records;
    private static final String STATS_FILE = "mastermind_stats.csv";

    public StatisticsManager() {
        this.records = new ArrayList<>();
        loadStatistics();
    }

    public void addRecord(GameRecord record) {
        if (record != null) {
            records.add(record);
        }
    }

    public void saveStatistics() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(STATS_FILE))) {
            writer.println("won,attempts,score,difficulty,strategy,time_seconds,timestamp");

            for (GameRecord record : records) {
                writer.println(record.toCSV());
            }
        } catch (IOException e) {
            System.err.println("Warning: Could not save statistics: " + e.getMessage());
        }
    }

    public void loadStatistics() {
        File file = new File(STATS_FILE);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 7) {
                    try {
                        GameRecord record = new GameRecord(
                                Boolean.parseBoolean(parts[0]),
                                Integer.parseInt(parts[1]),
                                Integer.parseInt(parts[2]),
                                parts[3],
                                parts[4],
                                Long.parseLong(parts[5]),
                                parts[6]
                        );
                        records.add(record);
                    } catch (Exception e) {
                        System.err.println("Skipping invalid record: " + line);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Warning: Could not load statistics: " + e.getMessage());
        }
    }

    public void displayOverallStatistics(ConsoleUI ui) {
        if (records.isEmpty()) {
            return;
        }

        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         OVERALL STATISTICS                 ║");
        System.out.println("╚════════════════════════════════════════════╝");

        int totalGames = records.size();
        long wins = records.stream().filter(GameRecord::isWon).count();
        double winRate = (double) wins / totalGames * 100;

        System.out.println("\nGeneral Statistics:");
        System.out.printf("  Total games played: %d\n", totalGames);
        System.out.printf("  Wins: %d | Losses: %d\n", wins, totalGames - wins);
        System.out.printf("  Win rate: %.1f%%\n", winRate);

        int highScore = records.stream()
                .mapToInt(GameRecord::getScore)
                .max()
                .orElse(0);
        System.out.printf("  High score: %d points\n", highScore);

        double avgAttempts = records.stream()
                .filter(GameRecord::isWon)
                .mapToInt(GameRecord::getAttempts)
                .average()
                .orElse(0);
        System.out.printf("  Average attempts (wins): %.1f\n", avgAttempts);

        displayDifficultyBreakdown();
        displayStrategyBreakdown();
        displayLeaderboard();
    }

    private void displayDifficultyBreakdown() {
        System.out.println("\nPerformance by Difficulty:");

        for (Difficulty diff : Difficulty.values()) {
            List<GameRecord> diffRecords = records.stream()
                    .filter(r -> r.getDifficulty() == diff)
                    .collect(Collectors.toList());

            if (!diffRecords.isEmpty()) {
                long diffWins = diffRecords.stream().filter(GameRecord::isWon).count();
                double diffWinRate = (double) diffWins / diffRecords.size() * 100;

                System.out.printf("  %s: %d/%d wins (%.1f%%)\n",
                        diff.name(),
                        diffWins,
                        diffRecords.size(),
                        diffWinRate);
            }
        }
    }

    private void displayStrategyBreakdown() {
        System.out.println("\nPerformance vs AI Strategies:");

        String[] strategies = {"Honest", "Deceptive", "Adaptive Deceptive"};

        for (String strategy : strategies) {
            List<GameRecord> stratRecords = records.stream()
                    .filter(r -> r.getAiStrategy().equals(strategy))
                    .collect(Collectors.toList());

            if (!stratRecords.isEmpty()) {
                long stratWins = stratRecords.stream().filter(GameRecord::isWon).count();
                double stratWinRate = (double) stratWins / stratRecords.size() * 100;

                System.out.printf("  %s: %d/%d wins (%.1f%%)\n",
                        strategy,
                        stratWins,
                        stratRecords.size(),
                        stratWinRate);
            }
        }
    }

    private void displayLeaderboard() {
        System.out.println("\nTop 5 High Scores:");

        List<GameRecord> topScores = records.stream()
                .filter(GameRecord::isWon)
                .sorted(Comparator.comparingInt(GameRecord::getScore).reversed())
                .limit(5)
                .collect(Collectors.toList());

        for (int i = 0; i < topScores.size(); i++) {
            GameRecord record = topScores.get(i);
            System.out.printf("  %d. %d points - %d attempts on %s (%s)\n",
                    i + 1,
                    record.getScore(),
                    record.getAttempts(),
                    record.getDifficulty().name(),
                    record.getTimestamp().toLocalDate());
        }
    }

    public List<GameRecord> getRecords() {
        return new ArrayList<>(records);
    }
}
