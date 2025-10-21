package ui;

import ai.AIStrategy;
import model.Code;
import model.Difficulty;
import model.Feedback;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner scanner;
    private static final String[] COLOR_NAMES = {
            "Red", "Blue", "Green", "Yellow", "Orange", "Purple", "White", "Black"
    };

    public ConsoleUI() {
        this.scanner = new Scanner(System.in);
    }

    public void displayWelcome() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║     MASTERMIND: DECEPTION EDITION         ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("\nCrack the code before the AI outsmarts you...\n");
    }

    public Difficulty getDifficultyChoice() {
        System.out.println("SELECT DIFFICULTY:");
        System.out.println("1. EASY   - " + Difficulty.EASY.getDescription());
        System.out.println("2. MEDIUM - " + Difficulty.MEDIUM.getDescription());
        System.out.println("3. HARD   - " + Difficulty.HARD.getDescription());
        System.out.println("4. EXPERT - " + Difficulty.EXPERT.getDescription());

        while (true) {
            System.out.print("\nYour choice (1-4): ");
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1: return Difficulty.EASY;
                    case 2: return Difficulty.MEDIUM;
                    case 3: return Difficulty.HARD;
                    case 4: return Difficulty.EXPERT;
                }
            } catch (NumberFormatException e) {
                // Continue loop
            }
            System.out.println("Invalid choice. Enter 1-4.");
        }
    }

    public void displayDifficultyInfo(Difficulty difficulty) {
        System.out.println("\n→ Difficulty: " + difficulty.name());
        System.out.println("  Code length: " + difficulty.getCodeLength());
        System.out.println("  Colors available: " + difficulty.getNumColors());
        System.out.println("  Max attempts: " + difficulty.getMaxAttempts());
        System.out.println("  Score multiplier: x" + difficulty.getScoreMultiplier());
        System.out.println();
    }

    public void displayGameRules(Difficulty difficulty) {
        System.out.println("RULES:");
        System.out.println("- Code length: " + difficulty.getCodeLength() + " positions");
        System.out.println("- Available colors: " + difficulty.getNumColors() +
                " (0-" + (difficulty.getNumColors()-1) + ")");
        System.out.println("- Maximum attempts: " + difficulty.getMaxAttempts());
        System.out.println("- Exact match: Right color in right position");
        System.out.println("- Partial match: Right color in wrong position\n");

        displayColorReference(difficulty.getNumColors());
    }

    public void displayColorReference(int numColors) {
        System.out.println("COLOR REFERENCE:");
        for (int i = 0; i < numColors; i++) {
            System.out.println("  " + i + " = " + COLOR_NAMES[i]);
        }
        System.out.println();
    }

    public void displayStrategies() {
        System.out.println("SELECT AI STRATEGY:");
        System.out.println("1. Honest - Always tells the truth");
        System.out.println("2. Deceptive - Occasionally lies to mislead you");
        System.out.println("3. Adaptive Deceptive - Increases deception when you're doing well");
    }

    public int getStrategyChoice() {
        while (true) {
            System.out.print("\nYour choice (1-3): ");
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= 1 && choice <= 3) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                // Continue loop
            }
            System.out.println("Invalid choice. Enter 1, 2, or 3.");
        }
    }

    public void displayStrategyInfo(AIStrategy strategy) {
        System.out.println("\n→ Strategy selected: " + strategy.getStrategyName());
        System.out.println("  " + strategy.getStrategyDescription());
        System.out.println();
    }

    public void displayAttemptNumber(int current, int max) {
        System.out.println("─────────────────────────────────────────");
        System.out.println("ATTEMPT " + current + " of " + max);
        System.out.println("─────────────────────────────────────────");
    }

    public Code getPlayerGuess(int codeLength, int numColors) {
        while (true) {
            System.out.print("Enter your guess (" + codeLength + " digits, 0-" +
                    (numColors-1) + "): ");
            String input = scanner.nextLine().trim().replaceAll("\\s+", "");

            if (input.length() != codeLength) {
                System.out.println("Error: Must enter exactly " + codeLength + " digits");
                continue;
            }

            try {
                int[] pegs = new int[codeLength];
                boolean valid = true;

                for (int i = 0; i < codeLength; i++) {
                    int digit = Character.getNumericValue(input.charAt(i));
                    if (digit < 0 || digit >= numColors) {
                        System.out.println("Error: Each digit must be between 0 and " +
                                (numColors-1));
                        valid = false;
                        break;
                    }
                    pegs[i] = digit;
                }

                if (valid) {
                    return new Code(pegs, numColors);
                }
            } catch (Exception e) {
                System.out.println("Error: Invalid input format");
            }
        }
    }

    public void displayFeedback(Code guess, Feedback feedback) {
        System.out.println("\nYour guess: " + formatCode(guess));
        System.out.println("Feedback: " + feedback);
        System.out.println();
    }

    public void displayHistory(List<Code> guesses, List<Feedback> feedbacks) {
        if (guesses.isEmpty()) return;

        System.out.println("GUESS HISTORY:");
        for (int i = 0; i < guesses.size(); i++) {
            System.out.printf("%2d. %s → %s\n",
                    i + 1,
                    formatCode(guesses.get(i)),
                    feedbacks.get(i));
        }
        System.out.println();
    }

    private String formatCode(Code code) {
        int[] pegs = code.getPegs();
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < pegs.length; i++) {
            if (i > 0) sb.append(" ");
            sb.append(pegs[i]);
        }
        sb.append("]");
        return sb.toString();
    }

    public void displayVictory(int attempts, int score) {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║              VICTORY!                      ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("\nYou cracked the code in " + attempts + " attempts!");
        System.out.println("Score: " + score + " points");
    }

    public void displayDefeat(Code secretCode) {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║              DEFEAT                        ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("\nOut of attempts. The secret code was: " + formatCode(secretCode));
    }

    public void displayStrategyReveal(AIStrategy strategy) {
        System.out.println("\nAI Strategy used: " + strategy.getStrategyName());
        System.out.println(strategy.getStrategyDescription());
    }

    public void displayAnalysis(String analysis) {
        System.out.println(analysis);
    }

    public boolean askPlayAgain() {
        System.out.print("\nPlay again? (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();
        return response.startsWith("y");
    }

    public void displayGoodbye() {
        System.out.println("\nThanks for playing. Efficiency achieved.");
    }
}