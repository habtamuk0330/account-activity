// Account Activity Analyzer
// Identifies simulated accounts with suspicious numbers of failed login attempts.
// NOTE: All account data is simulated. No real usernames or passwords are collected.

import java.util.Scanner;

public class AccountActivityAnalyzer {

    // Constants
    public static final int NUM_ACCOUNTS = 5;          // number of accounts to collect
    public static final int SUSPICIOUS_THRESHOLD = 5;  // 5 or more failures = suspicious

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] accountIds = new String[NUM_ACCOUNTS];
        int[] failedAttempts = new int[NUM_ACCOUNTS];

        // ===================== Question 1 =====================
        System.out.println("===== Account Login Data Collection =====");
        System.out.println("(Use simulated account IDs only, e.g., ACC101)\n");
        collectAccountData(input, accountIds, failedAttempts);
        displayAccountData(accountIds, failedAttempts);

        // ===================== Question 2 =====================
        identifySuspiciousAccounts(accountIds, failedAttempts, SUSPICIOUS_THRESHOLD);

        // ===================== Question 3 =====================
        displaySummary(accountIds, failedAttempts);

        input.close();
    }

    // ------------------------------------------------------------------
    // Question 1 methods
    // ------------------------------------------------------------------

    // Collects an account ID and number of failed login attempts for each account.
    public static void collectAccountData(Scanner input, String[] accountIds, int[] failedAttempts) {
        for (int i = 0; i < accountIds.length; i++) {
            accountIds[i] = readAccountId(input, i + 1);
            failedAttempts[i] = readNonNegativeInt(input,
                    "Enter failed login attempts for " + accountIds[i] + ": ");
        }
    }

    // Reads a non-empty account ID that contains only letters, digits, '-' or '_'.
    public static String readAccountId(Scanner input, int accountNumber) {
        while (true) {
            System.out.print("Enter simulated account ID #" + accountNumber + ": ");
            String id = input.nextLine().trim();

            if (id.isEmpty()) {
                System.out.println("Invalid: account ID cannot be empty. Try again.");
            } else if (!id.matches("[A-Za-z0-9_-]{1,20}")) {
                System.out.println("Invalid: use 1-20 letters, digits, '-' or '_' only. Try again.");
            } else {
                return id;
            }
        }
    }

    // Reads an integer >= 0, rejecting text, decimals, and negative numbers.
    public static int readNonNegativeInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value < 0) {
                    System.out.println("Invalid: value cannot be negative. Try again.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid: please enter a whole number (0 or greater). Try again.");
            }
        }
    }

    // Displays each account ID with its failed login attempts.
    public static void displayAccountData(String[] accountIds, int[] failedAttempts) {
        System.out.println("\n===== Account Login Records =====");
        System.out.printf("%-12s %s%n", "Account ID", "Failed Attempts");
        for (int i = 0; i < accountIds.length; i++) {
            System.out.printf("%-12s %d%n", accountIds[i], failedAttempts[i]);
        }
    }

    // ------------------------------------------------------------------
    // Question 2 method
    // ------------------------------------------------------------------

    // Flags accounts with failed attempts >= threshold; returns the number flagged.
    public static int identifySuspiciousAccounts(String[] accountIds, int[] failedAttempts, int threshold) {
        System.out.println("\n===== Suspicious Activity Report =====");

        if (!isValidData(accountIds, failedAttempts)) {
            System.out.println("Error: account data is missing or invalid. Analysis skipped.");
            return 0;
        }

        int flaggedCount = 0;
        for (int i = 0; i < accountIds.length; i++) {
            if (failedAttempts[i] >= threshold) {
                System.out.println("FLAGGED: " + accountIds[i]
                        + " (" + failedAttempts[i] + " failed attempts)");
                flaggedCount++;
            }
        }

        System.out.println("Total accounts flagged: " + flaggedCount);
        if (flaggedCount > 0) {
            System.out.println("Suspicious account activity detected.");
        } else {
            System.out.println("No suspicious account activity detected.");
        }
        return flaggedCount;
    }

    // ------------------------------------------------------------------
    // Question 3 methods
    // ------------------------------------------------------------------

    // Checks that both arrays exist, are not empty, have matching lengths,
    // and contain no null IDs or negative attempt counts.
    public static boolean isValidData(String[] accountIds, int[] failedAttempts) {
        if (accountIds == null || failedAttempts == null) {
            return false;
        }
        if (accountIds.length == 0 || accountIds.length != failedAttempts.length) {
            return false;
        }
        for (int i = 0; i < accountIds.length; i++) {
            if (accountIds[i] == null || failedAttempts[i] < 0) {
                return false;
            }
        }
        return true;
    }

    // Returns the total failed login attempts across all accounts.
    public static int calculateTotal(int[] failedAttempts) {
        int total = 0;
        for (int i = 0; i < failedAttempts.length; i++) {
            total += failedAttempts[i];
        }
        return total;
    }

    // Returns the index of the account with the most failed attempts.
    public static int findHighestIndex(int[] failedAttempts) {
        int highestIndex = 0;
        for (int i = 1; i < failedAttempts.length; i++) {
            if (failedAttempts[i] > failedAttempts[highestIndex]) {
                highestIndex = i;
            }
        }
        return highestIndex;
    }

    // Returns the average failed attempts per account (0.0 if there are no accounts).
    public static double calculateAverage(int[] failedAttempts) {
        if (failedAttempts.length == 0) {
            return 0.0;
        }
        return (double) calculateTotal(failedAttempts) / failedAttempts.length;
    }

    // Displays the account activity summary, handling invalid or empty data.
    public static void displaySummary(String[] accountIds, int[] failedAttempts) {
        System.out.println("\n===== Account Activity Summary =====");

        if (!isValidData(accountIds, failedAttempts)) {
            System.out.println("Error: no valid account records to summarize.");
            return;
        }

        try {
            int total = calculateTotal(failedAttempts);
            int highestIndex = findHighestIndex(failedAttempts);
            double average = calculateAverage(failedAttempts);

            System.out.println("Total failed login attempts: " + total);
            System.out.println("Account with most failed attempts: " + accountIds[highestIndex]
                    + " (" + failedAttempts[highestIndex] + ")");
            System.out.printf("Average failed attempts per account: %.2f%n", average);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: attempted to access an invalid array position.");
        }
    }
}
