
public class BankAccount {

    private double balance;

    // Constructor
    public BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException(
                "Initial balance cannot be negative."
            );
        }

        this.balance = initialBalance;
    }

    // Deposit money
    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit amount must be positive."
            );
        }

        balance += amount;

        System.out.println("Deposit successful!");
        System.out.printf("Current Balance: %.2f%n", balance);
    }

    // Withdraw money
    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Withdrawal amount must be positive."
            );
        }

        if (amount > balance) {
            throw new IllegalArgumentException(
                "Insufficient balance!"
            );
        }

        balance -= amount;

        System.out.println("Withdrawal successful!");
        System.out.printf("Current Balance: %.2f%n", balance);
    }

    // Check balance
    public double getBalance() {
        return balance;
    }
}
