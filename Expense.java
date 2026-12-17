
import java.util.Scanner;

public class ExpenseTracker {

    static double totalExpense = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Total Expense");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Expense Amount: ");
                    double amount = sc.nextDouble();

                    if (amount > 0) {
                        totalExpense += amount;
                        System.out.println("Expense Added Successfully!");
                    } else {
                        System.out.println("Enter a valid amount!");
                    }
                    break;

                case 2:
                    System.out.println("Total Expense: Rs. " + totalExpense);
                    break;

                case 3:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}
