// Tests Question 3 error handling with empty and invalid arrays.
public class EdgeCaseTest {
    public static void main(String[] args) {
        System.out.println("--- Test: empty arrays ---");
        AccountActivityAnalyzer.identifySuspiciousAccounts(new String[0], new int[0], 5);
        AccountActivityAnalyzer.displaySummary(new String[0], new int[0]);

        System.out.println("\n--- Test: mismatched array lengths ---");
        AccountActivityAnalyzer.displaySummary(new String[]{"ACC1", "ACC2"}, new int[]{3});

        System.out.println("\n--- Test: negative value in data ---");
        AccountActivityAnalyzer.displaySummary(new String[]{"ACC1"}, new int[]{-2});

        System.out.println("\n--- Test: null arrays ---");
        AccountActivityAnalyzer.displaySummary(null, null);
    }
}
