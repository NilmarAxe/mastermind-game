package ai;

import model.Code;
import model.Feedback;
import java.util.List;
import java.util.Random;

public class DeceptiveStrategy implements AIStrategy {
    private final Random rand = new Random();
    private final double deceptionProbability;
    private int liesCount = 0;

    public DeceptiveStrategy(double deceptionProbability) {
        this.deceptionProbability = Math.min(0.4, Math.max(0.1, deceptionProbability));
    }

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

        if (rand.nextDouble() < deceptionProbability) {
            liesCount++;
            return generateDeceptiveFeedback(trueFeedback, actualSecret.getLength());
        }

        return trueFeedback;
    }

    private Feedback generateDeceptiveFeedback(Feedback truth, int codeLength) {
        int exact = truth.getExactMatches();
        int partial = truth.getPartialMatches();

        int totalMatches = exact + partial;
        int maxPossible = codeLength;

        int newExact = exact;
        int newPartial = partial;

        int deceptionType = rand.nextInt(3);

        switch (deceptionType) {
            case 0:
                if (exact > 0 && rand.nextBoolean()) {
                    newExact = Math.max(0, exact - 1);
                    if (totalMatches < maxPossible) {
                        newPartial = Math.min(maxPossible - newExact, partial + 1);
                    }
                }
                break;
            case 1:
                if (partial > 0) {
                    newPartial = Math.max(0, partial - 1);
                }
                break;
            case 2:
                if (totalMatches < maxPossible && rand.nextBoolean()) {
                    if (rand.nextBoolean() && exact < maxPossible - 1) {
                        newExact = exact + 1;
                    } else if (partial < maxPossible - exact) {
                        newPartial = partial + 1;
                    }
                }
                break;
        }

        return new Feedback(newExact, newPartial);
    }

    @Override
    public String getStrategyName() {
        return "Deceptive";
    }

    @Override
    public String getStrategyDescription() {
        return String.format("Occasionally lies (%.0f%% chance) to mislead the player",
                deceptionProbability * 100);
    }

    @Override
    public double getDeceptionRate() {
        return deceptionProbability;
    }

    public int getLiesCount() {
        return liesCount;
    }
}
