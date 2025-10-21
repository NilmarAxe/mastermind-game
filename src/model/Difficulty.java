package model;

public enum Difficulty {
    EASY(6, 12, 1, "More attempts, simpler codes"),
    MEDIUM(4, 10, 2, "Balanced challenge"),
    HARD(4, 8, 3, "Fewer attempts, strategic thinking required"),
    EXPERT(5, 7, 5, "Maximum colors and minimum attempts");

    private final int codeLength;
    private final int maxAttempts;
    private final int scoreMultiplier;
    private final String description;

    Difficulty(int codeLength, int maxAttempts, int scoreMultiplier, String description) {
        this.codeLength = codeLength;
        this.maxAttempts = maxAttempts;
        this.scoreMultiplier = scoreMultiplier;
        this.description = description;
    }

    public int getCodeLength() {
        return codeLength;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public int getScoreMultiplier() {
        return scoreMultiplier;
    }

    public String getDescription() {
        return description;
    }

    public int getNumColors() {
        switch (this) {
            case EASY: return 4;
            case MEDIUM: return 6;
            case HARD: return 6;
            case EXPERT: return 8;
            default: return 6;
        }
    }
}
