package ai;

import model.Code;
import model.Feedback;
import java.util.List;
import java.util.Random;

public class AdaptiveDeceptiveStrategy implements AIStrategy {
    private final Random rand = new Random();
    private int consecutiveImprovement = 0;
    private int totalLies = 0;

    @Override
    public Feedback provideFeedback(Code playerGuess, Code actualSecret, List<Code> guessHistory) {
        if (playerGuess == null || actualSecret == null) {
            throw new IllegalArgumentException("Codes cannot be null");
        }

        Feedback trueFeedback = actualSecret.compare(playerGuess);

        if (trueFeedback.isWin(actualSecret.getLength())) {
            return trueFeedback;
        }

        if (guessHistory.size() < 2) {
            return trueFeedback;
        }

        trackPlayerProgress(guessHistory, actualSecret);

        double deceptionChance = calculateDeceptionProbability();

        if (rand.nextDouble() < deceptionChance) {
            totalLies++;
            return generateStrategicDeception(trueFeedback, actualSecret, guessHistory);
        }

        return trueFeedback;
    }

    private void trackPlayerProgress(List<Code> guessHistory, Code actualSecret) {
        if (guessHistory.size() < 2) {
            consecutiveImprovement = 0;
            return;
        }

        int lastIndex = guessHistory.size() - 1;
        Code lastGuess = guessHistory.get(lastIndex);
        Code previousGuess = guessHistory.get(lastIndex - 1);

        Feedback lastFeedback = actualSecret.compare(lastGuess);
        Feedback previousFeedback = actualSecret.compare(previousGuess);

        int lastTotal = lastFeedback.getExactMatches() + lastFeedback.getPartialMatches();
        int prevTotal = previousFeedback.getExactMatches() + previousFeedback.getPartialMatches();

        if (lastTotal > prevTotal || lastFeedback.getExactMatches() > previousFeedback.getExactMatches()) {
            consecutiveImprovement++;
        } else {
            consecutiveImprovement = 0;
        }
    }

    private double calculateDeceptionProbability() {
        double baseProbability = 0.25;
        double improvementPenalty = consecutiveImprovement * 0.08;
        return Math.min(0.45, baseProbability + improvementPenalty);
    }

    private Feedback generateStrategicDeception(Feedback truth, Code actualSecret, List<Code> guessHistory) {
        int exact = truth.getExactMatches();
        int partial = truth.getPartialMatches();
        int codeLength = actualSecret.getLength();

        if (consecutiveImprovement >= 2 && exact > 0) {
            int newExact = Math.max(0, exact - 1);
            int newPartial = Math.min(codeLength - newExact, partial + 1);
            return new Feedback(newExact, newPartial);
        }

        if (exact > 0 && rand.nextDouble() < 0.6) {
            return new Feedback(Math.max(0, exact - 1), partial);
        }

        if (partial > 0 && rand.nextDouble() < 0.4) {
            return new Feedback(exact, Math.max(0, partial - 1));
        }

        return truth;
    }

    @Override
    public String getStrategyName() {
        return "Adaptive Deceptive";
    }

    @Override
    public String getStrategyDescription() {
        return "Analyzes player progress and increases deception when detecting improvement patterns";
    }

    @Override
    public double getDeceptionRate() {
        return calculateDeceptionProbability();
    }

    public int getTotalLies() {
        return totalLies;
    }
}