
package banking;

public class BankAccount {

    // Attributes
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // Default constructor
    public BankAccount() {
        this.accountNumber = "UNKNOWN";
        this.accountHolder = "UNKNOWN";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // Parameterised constructor
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {

        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0.0;
        }
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    // Setters
    public void setAccountNumber(String accountNumber) {
        if (accountNumber != null && !accountNumber.trim().isEmpty()) {
            this.accountNumber = accountNumber;
        }
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null &&
            (accountType.equalsIgnoreCase("Savings") ||
             accountType.equalsIgnoreCase("Current"))) {
            this.accountType = accountType;
        }
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdrawal method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    // Display account details
    public void displayAccountDetails() {
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: KSh " + balance);
    }
}
