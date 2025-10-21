package model;

public class Feedback {
    private final int exactMatches;
    private final int partialMatches;

    public Feedback(int exactMatches, int partialMatches) {
        if (exactMatches < 0 || partialMatches < 0) {
            throw new IllegalArgumentException("Match counts cannot be negative");
        }
        this.exactMatches = exactMatches;
        this.partialMatches = partialMatches;
    }

    public int getExactMatches() {
        return exactMatches;
    }

    public int getPartialMatches() {
        return partialMatches;
    }

    public int getTotalMatches() {
        return exactMatches + partialMatches;
    }

    public boolean isWin(int codeLength) {
        return exactMatches == codeLength;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Feedback)) return false;
        Feedback other = (Feedback) obj;
        return this.exactMatches == other.exactMatches &&
                this.partialMatches == other.partialMatches;
    }

    @Override
    public int hashCode() {
        return exactMatches * 31 + partialMatches;
    }

    @Override
    public String toString() {
        return String.format("[Exact: %d, Partial: %d]", exactMatches, partialMatches);
    }
}