package test;

import model.Code;
import model.Feedback;

public class CodeTest {

    public static void runAllTests() {
        System.out.println("Running Code Tests...");

        testCodeCreation();
        testCodeComparison();
        testExactMatches();
        testPartialMatches();
        testMixedMatches();
        testNoMatches();
        testEdgeCases();

        System.out.println("All Code tests passed!\n");
    }

    private static void testCodeCreation() {
        Code code = new Code(4, 6);
        assert code.getLength() == 4 : "Code length should be 4";
        assert code.getColors() == 6 : "Code colors should be 6";

        int[] pegs = {0, 1, 2, 3};
        Code code2 = new Code(pegs, 6);
        assert code2.getPegs()[0] == 0 : "First peg should be 0";
        assert code2.getPegs()[3] == 3 : "Fourth peg should be 3";
    }

    private static void testCodeComparison() {
        int[] pegs1 = {0, 1, 2, 3};
        int[] pegs2 = {0, 1, 2, 3};

        Code code1 = new Code(pegs1, 6);
        Code code2 = new Code(pegs2, 6);

        assert code1.equals(code2) : "Identical codes should be equal";
    }

    private static void testExactMatches() {
        int[] secret = {0, 1, 2, 3};
        int[] guess = {0, 1, 2, 3};

        Code secretCode = new Code(secret, 6);
        Code guessCode = new Code(guess, 6);

        Feedback feedback = secretCode.compare(guessCode);

        assert feedback.getExactMatches() == 4 : "Should have 4 exact matches";
        assert feedback.getPartialMatches() == 0 : "Should have 0 partial matches";
    }

    private static void testPartialMatches() {
        int[] secret = {0, 1, 2, 3};
        int[] guess = {1, 0, 3, 2};

        Code secretCode = new Code(secret, 6);
        Code guessCode = new Code(guess, 6);

        Feedback feedback = secretCode.compare(guessCode);

        assert feedback.getExactMatches() == 0 : "Should have 0 exact matches";
        assert feedback.getPartialMatches() == 4 : "Should have 4 partial matches";
    }

    private static void testMixedMatches() {
        int[] secret = {0, 1, 2, 3};
        int[] guess = {0, 2, 1, 4};

        Code secretCode = new Code(secret, 6);
        Code guessCode = new Code(guess, 6);

        Feedback feedback = secretCode.compare(guessCode);

        assert feedback.getExactMatches() == 1 : "Should have 1 exact match";
        assert feedback.getPartialMatches() == 2 : "Should have 2 partial matches";
    }

    private static void testNoMatches() {
        int[] secret = {0, 1, 2, 3};
        int[] guess = {4, 5, 4, 5};

        Code secretCode = new Code(secret, 6);
        Code guessCode = new Code(guess, 6);

        Feedback feedback = secretCode.compare(guessCode);

        assert feedback.getExactMatches() == 0 : "Should have 0 exact matches";
        assert feedback.getPartialMatches() == 0 : "Should have 0 partial matches";
    }

    private static void testEdgeCases() {
        int[] secret = {0, 0, 1, 1};
        int[] guess = {1, 1, 0, 0};

        Code secretCode = new Code(secret, 6);
        Code guessCode = new Code(guess, 6);

        Feedback feedback = secretCode.compare(guessCode);

        assert feedback.getExactMatches() == 0 : "Should have 0 exact matches";
        assert feedback.getPartialMatches() == 4 : "Should have 4 partial matches";

        int[] secret2 = {0, 0, 0, 1};
        int[] guess2 = {0, 0, 1, 2};

        Code secretCode2 = new Code(secret2, 6);
        Code guessCode2 = new Code(guess2, 6);

        Feedback feedback2 = secretCode2.compare(guessCode2);

        assert feedback2.getExactMatches() == 2 : "Should have 2 exact matches";
        assert feedback2.getPartialMatches() == 1 : "Should have 1 partial match";
    }
}