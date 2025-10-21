package ai;

import model.Code;
import model.Feedback;
import java.util.List;

public class HonestStrategy implements AIStrategy {
    @Override
    public Feedback provideFeedback(Code playerGuess, Code actualSecret, List<Code> guessHistory) {
        if (playerGuess == null || actualSecret == null) {
            throw new IllegalArgumentException("Codes cannot be null");
        }
        return actualSecret.compare(playerGuess);
    }

    @Override
    public String getStrategyName() {
        return "Honest";
    }

    @Override
    public String getStrategyDescription() {
        return "Provides accurate feedback every time";
    }

    @Override
    public double getDeceptionRate() {
        return 0.0;
    }
}