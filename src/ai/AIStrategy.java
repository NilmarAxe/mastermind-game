package ai;

import model.Code;
import model.Feedback;
import java.util.List;

public interface AIStrategy {
    Feedback provideFeedback(Code playerGuess, Code actualSecret, List<Code> guessHistory);
    String getStrategyName();
    String getStrategyDescription();
    double getDeceptionRate();
}