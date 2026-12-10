
package banking;

public class Main {

    public static void main(String[] args) {

        // Create the first bank account
        BankAccount account1 = new BankAccount(
            "ACC001", "John Kamau", "Savings", 50000
        );

        // Create the second bank account
        BankAccount account2 = new BankAccount();

        // Set details for the second account
        account2.setAccountNumber("ACC002");
        account2.setAccountHolder("Mary Wanjiku");
        account2.setAccountType("Current");

        // Display account details
        System.out.println("===== ACCOUNT 1 =====");
        account1.displayAccountDetails();

        System.out.println("\n===== ACCOUNT 2 =====");
        account2.displayAccountDetails();

        // Deposit money
        System.out.println("\n===== DEPOSIT =====");
        account1.deposit(10000);

        // Withdraw money
        System.out.println("\n===== WITHDRAWAL =====");
        account1.withdraw(5000);

        // Test invalid transactions
        System.out.println("\n===== INVALID TRANSACTIONS =====");
        account1.deposit(-2000);
        account1.withdraw(100000);

        // Display final balance
        System.out.println("\n===== FINAL BALANCE =====");
        account1.displayAccountDetails();
    }
}
