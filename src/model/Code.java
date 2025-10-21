package model;

import java.util.Arrays;
import java.util.Random;

public class Code {
    private final int[] pegs;
    private final int length;
    private final int colors;

    public Code(int length, int colors) {
        if (length <= 0 || colors <= 0) {
            throw new IllegalArgumentException("Length and colors must be positive");
        }
        this.length = length;
        this.colors = colors;
        this.pegs = new int[length];
    }

    public Code(int[] pegs, int colors) {
        if (pegs == null || pegs.length == 0) {
            throw new IllegalArgumentException("Pegs cannot be null or empty");
        }
        if (colors <= 0) {
            throw new IllegalArgumentException("Colors must be positive");
        }
        this.length = pegs.length;
        this.colors = colors;
        this.pegs = Arrays.copyOf(pegs, pegs.length);
        validatePegs();
    }

    private void validatePegs() {
        for (int peg : pegs) {
            if (peg < 0 || peg >= colors) {
                throw new IllegalArgumentException("Peg value out of range: " + peg);
            }
        }
    }

    public void generateRandom() {
        Random rand = new Random();
        for (int i = 0; i < length; i++) {
            pegs[i] = rand.nextInt(colors);
        }
    }

    public void generateRandom(long seed) {
        Random rand = new Random(seed);
        for (int i = 0; i < length; i++) {
            pegs[i] = rand.nextInt(colors);
        }
    }

    public Feedback compare(Code guess) {
        if (guess == null) {
            throw new IllegalArgumentException("Guess cannot be null");
        }
        if (guess.length != this.length) {
            throw new IllegalArgumentException("Guess length mismatch");
        }

        int exact = 0;
        int partial = 0;

        boolean[] usedSecret = new boolean[length];
        boolean[] usedGuess = new boolean[length];

        for (int i = 0; i < length; i++) {
            if (pegs[i] == guess.pegs[i]) {
                exact++;
                usedSecret[i] = true;
                usedGuess[i] = true;
            }
        }

        for (int i = 0; i < length; i++) {
            if (!usedGuess[i]) {
                for (int j = 0; j < length; j++) {
                    if (!usedSecret[j] && pegs[j] == guess.pegs[i]) {
                        partial++;
                        usedSecret[j] = true;
                        break;
                    }
                }
            }
        }

        return new Feedback(exact, partial);
    }

    public int[] getPegs() {
        return Arrays.copyOf(pegs, pegs.length);
    }

    public int getLength() {
        return length;
    }

    public int getColors() {
        return colors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Code)) return false;
        Code other = (Code) obj;
        return Arrays.equals(this.pegs, other.pegs);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(pegs);
    }

    @Override
    public String toString() {
        return Arrays.toString(pegs);
    }
}