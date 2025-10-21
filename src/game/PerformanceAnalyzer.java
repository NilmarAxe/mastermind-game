package game;

import ai.AIStrategy;
import model.Code;
import model.Feedback;
import model.GameState;
import java.util.List;

public class PerformanceAnalyzer {
    private final GameState gameState;
    private final AIStrategy strategy;

    public PerformanceAnalyzer(GameState gameState, AIStrategy strategy) {
        if (gameState == null || strategy == null) {
            throw new IllegalArgumentException("GameState and Strategy cannot be null");
        }
        this.gameState = gameState;
        this.strategy = strategy;
    }

    public String analyze() {
        StringBuilder analysis = new StringBuilder();

        analysis.append("\n=== PERFORMANCE ANALYSIS ===\n\n");

        analyzeEfficiency(analysis);
        analyzeProgressPattern(analysis);
        analyzeTimePerformance(analysis);
        analyzeStrategyImpact(analysis);
        provideRecommendations(analysis);

        return analysis.toString();
    }

    private void analyzeEfficiency(StringBuilder sb) {
        int attempts = gameState.getAttemptsUsed();
        boolean won = gameState.isPlayerWon();

        sb.append("Efficiency: ");
        if (won) {
            if (attempts <= 4) {
                sb.append("EXCELLENT - Solved quickly with minimal attempts\n");
            } else if (attempts <= 7) {
                sb.append("GOOD - Reasonable number of attempts\n");
            } else {
                sb.append("ACCEPTABLE - Required many attempts\n");
            }
        } else {
            sb.append("FAILED - Could not crack the code\n");
        }

        if (won) {
            sb.append("Score: ").append(gameState.calculateScore()).append(" points\n");
        }
    }

    private void analyzeProgressPattern(StringBuilder sb) {
        List<Feedback> feedbacks = gameState.getFeedbackHistory();

        if (feedbacks.size() < 2) return;

        sb.append("\nProgress Pattern: ");

        int improvements = 0;
        int regressions = 0;
        int plateaus = 0;

        for (int i = 1; i < feedbacks.size(); i++) {
            int prevScore = feedbacks.get(i-1).getExactMatches() * 2 +
                    feedbacks.get(i-1).getPartialMatches();
            int currScore = feedbacks.get(i).getExactMatches() * 2 +
                    feedbacks.get(i).getPartialMatches();

            if (currScore > prevScore) improvements++;
            else if (currScore < prevScore) regressions++;
            else plateaus++;
        }

        if (improvements > regressions * 2) {
            sb.append("SYSTEMATIC - Consistent improvement pattern\n");
        } else if (regressions > improvements) {
            sb.append("ERRATIC - Frequent backtracking detected\n");
        } else {
            sb.append("EXPLORATORY - Mixed approach with experimentation\n");
        }

        sb.append(String.format("  Improvements: %d | Regressions: %d | Plateaus: %d\n",
                improvements, regressions, plateaus));
    }

    private void analyzeTimePerformance(StringBuilder sb) {
        long totalSeconds = gameState.getElapsedTimeSeconds();
        int attempts = gameState.getAttemptsUsed();

        sb.append("\nTime Analysis: ");
        sb.append(String.format("%d seconds total (avg %.1f sec/attempt)\n",
                totalSeconds, (double)totalSeconds / attempts));

        if (totalSeconds < 60) {
            sb.append("  Pace: RAPID - Quick decision making\n");
        } else if (totalSeconds < 180) {
            sb.append("  Pace: STEADY - Thoughtful approach\n");
        } else {
            sb.append("  Pace: DELIBERATE - Careful analysis\n");
        }
    }

    private void analyzeStrategyImpact(StringBuilder sb) {
        sb.append("\nAI Strategy Impact: ");

        String strategyName = strategy.getStrategyName();

        if (strategyName.equals("Honest")) {
            sb.append("No deception - Pure skill test\n");
        } else if (strategyName.contains("Deceptive")) {
            sb.append("Deception was active - ");
            if (gameState.isPlayerWon()) {
                sb.append("You overcame the AI's lies\n");
            } else {
                sb.append("Deception may have contributed to failure\n");
            }
            sb.append(String.format("  Deception rate: %.0f%%\n",
                    strategy.getDeceptionRate() * 100));
        }
    }

    private void provideRecommendations(StringBuilder sb) {
        sb.append("\nWinning Strategies:\n");
        sb.append("1. Use systematic elimination: Test each position methodically\n");
        sb.append("2. Track contradictions: Deceptive feedback creates logical inconsistencies\n");
        sb.append("3. Prioritize exact matches: They're more reliable than partial matches\n");
        sb.append("4. Build a mental model: Map which colors work in which positions\n");

        if (!strategy.getStrategyName().equals("Honest")) {
            sb.append("5. Against deceptive AI: Look for feedback that contradicts previous patterns\n");
            sb.append("6. Trust early guesses more: Deception typically increases over time\n");
            sb.append("7. Use redundant validation: Sacrifice attempts to verify suspected lies\n");
        }
    }
}