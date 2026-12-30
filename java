import java.util.Scanner;

public class AIExpensePredictionSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] expenses = new double[3];
        double total = 0;

        System.out.println("===== AI EXPENSE PREDICTION SYSTEM =====");

        // Get previous 3 months' expenses
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter Month " + (i + 1) + " Expense: Rs.");
            expenses[i] = sc.nextDouble();
            total += expenses[i];
        }

        // Calculate average expense
        double average = total / 3;

        // Predict next month expense
        double prediction = average;

        System.out.println("\n===== EXPENSE REPORT =====");

        System.out.println("Total Expense: Rs." + total);
        System.out.println("Average Expense: Rs." + average);

        System.out.println("\nPredicted Next Month Expense: Rs."
                + prediction);

        // Budget analysis
        System.out.print("\nEnter Your Monthly Budget: Rs.");
        double budget = sc.nextDouble();

        if (prediction > budget) {
            System.out.println("Warning: Your expenses may exceed your budget!");
        } else {
            System.out.println("Good! Your expenses are within your budget.");
        }

        System.out.println("\nThank You!");
        sc.close();
    }
}
