package banking;

public class BankAccount {
    // Private attributes (Encapsulation)
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // 1. Default Constructor
    public BankAccount() {
        this.accountNumber = "ACC-000";
        this.accountHolder = "Unknown";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // 2. Parameterised Constructor
    public BankAccount(String accountNumber, String accountHolder, String accountType, double initialBalance) {
        // Business Rule Validation
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            System.out.println("Error: Account number cannot be empty.");
            this.accountNumber = "INVALID";
        } else {
            this.accountNumber = accountNumber;
        }

        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            System.out.println("Error: Account holder cannot be empty.");
            this.accountHolder = "INVALID";
        } else {
            this.accountHolder = accountHolder;
        }

        this.accountType = accountType;

        if (initialBalance < 0.0) {
            System.out.println("Error: Initial balance cannot be negative. Setting balance to 0.0.");
            this.balance = 0.0;
        } else {
            this.balance = initialBalance;
        }
    }

    // Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }

    // Setters 
    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Error: Account holder name cannot be empty.");
        }
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    // Deposit Method
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Deposited $" + amount + " to account " + accountNumber + ". New Balance: $" + this.balance);
        } else {
            System.out.println("Error: Deposit amount must be positive.");
        }
    }

    // Withdraw Method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
        } else if (amount > this.balance) {
            System.out.println("Error: Insufficient funds! Available balance: $" + this.balance + ", Attempted: $" + amount);
        } else {
            this.balance -= amount;
            System.out.println("Withdrew $" + amount + " from account " + accountNumber + ". Remaining Balance: $" + this.balance);
        }
    }

    // Display Account Details Method
    public void displayAccountDetails() {
        System.out.println("---------------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance        : $" + balance);
        System.out.println("---------------------------------");
    }
}