package test;

public class TestRunner {

    public static void main(String[] args) {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║          RUNNING UNIT TESTS                ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        try {
            CodeTest.runAllTests();
            FeedbackTest.runAllTests();
            AIStrategyTest.runAllTests();

            System.out.println("╔════════════════════════════════════════════╗");
            System.out.println("║       ALL TESTS PASSED SUCCESSFULLY!       ║");
            System.out.println("╚════════════════════════════════════════════╝\n");

        } catch (AssertionError e) {
            System.err.println("\n✗ TEST FAILED: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        } catch (Exception e) {
            System.err.println("\n✗ UNEXPECTED ERROR: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}