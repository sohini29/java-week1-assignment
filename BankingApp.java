
import java.util.Scanner;
import java.util.InputMismatchException;

public class BankingApp {

    private BankAccount account;
    private Scanner sc;

    // Constructor
    public BankingApp() {
        account = new BankAccount(10000.00);
        sc = new Scanner(System.in);
    }

    // Display banking menu
    public void start() {

        int choice = 0;

        do {
            System.out.println("\n===== BANKING APPLICATION =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Balance Inquiry");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        depositMoney();
                        break;

                    case 2:
                        withdrawMoney();
                        break;

                    case 3:
                        checkBalance();
                        break;

                    case 4:
                        System.out.println(
                            "Thank you for using our Banking Application!"
                        );
                        break;

                    default:
                        System.out.println(
                            "Invalid choice! Please select 1-4."
                        );
                }

            } catch (InputMismatchException e) {

                System.out.println(
                    "Invalid input! Please enter a numeric value."
                );

                sc.nextLine();
            }

        } while (choice != 4);

        sc.close();
    }

    // Deposit operation
    private void depositMoney() {

        try {
            System.out.print("Enter deposit amount: ");
            double amount = sc.nextDouble();

            account.deposit(amount);

        } catch (InputMismatchException e) {

            System.out.println(
                "Invalid input! Please enter a valid amount."
            );

            sc.nextLine();

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }

    // Withdrawal operation
    private void withdrawMoney() {

        try {
            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();

            account.withdraw(amount);

        } catch (InputMismatchException e) {

            System.out.println(
                "Invalid input! Please enter a valid amount."
            );

            sc.nextLine();

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }
    }

    // Balance inquiry
    private void checkBalance() {

        System.out.printf(
            "Current Balance: %.2f%n",
            account.getBalance()
        );
    }
}
