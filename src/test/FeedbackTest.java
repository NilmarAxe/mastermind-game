package test;

import model.Feedback;

public class FeedbackTest {

    public static void runAllTests() {
        System.out.println("Running Feedback Tests...");

        testFeedbackCreation();
        testIsWin();
        testFeedbackEquality();
        testTotalMatches();

        System.out.println("All Feedback tests passed!\n");
    }

    private static void testFeedbackCreation() {
        Feedback feedback = new Feedback(2, 1);
        assert feedback.getExactMatches() == 2 : "Exact matches should be 2";
        assert feedback.getPartialMatches() == 1 : "Partial matches should be 1";
    }

    private static void testIsWin() {
        Feedback winFeedback = new Feedback(4, 0);
        assert winFeedback.isWin(4) : "Should be a win with 4 exact matches";

        Feedback notWinFeedback = new Feedback(3, 1);
        assert !notWinFeedback.isWin(4) : "Should not be a win with 3 exact matches";
    }

    private static void testFeedbackEquality() {
        Feedback f1 = new Feedback(2, 1);
        Feedback f2 = new Feedback(2, 1);
        Feedback f3 = new Feedback(1, 2);

        assert f1.equals(f2) : "Identical feedbacks should be equal";
        assert !f1.equals(f3) : "Different feedbacks should not be equal";
    }

    private static void testTotalMatches() {
        Feedback feedback = new Feedback(2, 3);
        assert feedback.getTotalMatches() == 5 : "Total matches should be 5";
    }
}