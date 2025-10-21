package test;

import ai.*;
import model.Code;
import model.Feedback;
import java.util.ArrayList;
import java.util.List;

public class AIStrategyTest {

    public static void runAllTests() {
        System.out.println("Running AI Strategy Tests...");

        testHonestStrategy();
        testDeceptiveStrategyConsistency();
        testAdaptiveStrategyProgressTracking();

        System.out.println("All AI Strategy tests passed!\n");
    }

    private static void testHonestStrategy() {
        HonestStrategy strategy = new HonestStrategy();

        int[] secret = {0, 1, 2, 3};
        int[] guess = {0, 1, 3, 2};

        Code secretCode = new Code(secret, 6);
        Code guessCode = new Code(guess, 6);

        List<Code> history = new ArrayList<>();

        Feedback feedback = strategy.provideFeedback(guessCode, secretCode, history);

        assert feedback.getExactMatches() == 2 : "Honest strategy should give exact feedback";
        assert feedback.getPartialMatches() == 2 : "Honest strategy should give exact feedback";
        assert strategy.getDeceptionRate() == 0.0 : "Honest strategy should have 0% deception";
    }

    private static void testDeceptiveStrategyConsistency() {
        DeceptiveStrategy strategy = new DeceptiveStrategy(0.3);

        int[] secret = {0, 1, 2, 3};
        Code secretCode = new Code(secret, 6);

        List<Code> history = new ArrayList<>();
        history.add(new Code(new int[]{0, 0, 0, 0}, 6));
        history.add(new Code(new int[]{1, 1, 1, 1}, 6));

        int deceptiveCount = 0;
        int trials = 100;

        for (int i = 0; i < trials; i++) {
            int[] guess = {0, 1, 3, 2};
            Code guessCode = new Code(guess, 6);

            Feedback truthFeedback = secretCode.compare(guessCode);
            Feedback aiFeedback = strategy.provideFeedback(guessCode, secretCode, history);

            if (!truthFeedback.equals(aiFeedback)) {
                deceptiveCount++;
            }
        }

        double actualDeceptionRate = (double) deceptiveCount / trials;
        assert actualDeceptionRate > 0.1 && actualDeceptionRate < 0.5 :
                "Deception rate should be reasonable";
    }

    private static void testAdaptiveStrategyProgressTracking() {
        AdaptiveDeceptiveStrategy strategy = new AdaptiveDeceptiveStrategy();

        int[] secret = {0, 1, 2, 3};
        Code secretCode = new Code(secret, 6);

        List<Code> history = new ArrayList<>();
        history.add(new Code(new int[]{4, 4, 4, 4}, 6));
        history.add(new Code(new int[]{0, 4, 4, 4}, 6));
        history.add(new Code(new int[]{0, 1, 4, 4}, 6));

        int[] guess = {0, 1, 2, 4};
        Code guessCode = new Code(guess, 6);

        Feedback feedback = strategy.provideFeedback(guessCode, secretCode, history);

        assert feedback != null : "Adaptive strategy should provide feedback";
        assert strategy.getDeceptionRate() >= 0.25 : "Deception should increase with progress";
    }
}