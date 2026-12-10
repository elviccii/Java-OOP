package banking;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== BANKING APPLICATION DEMO ===\n");

        // 1. Create two bank account objects
        BankAccount account1 = new BankAccount("ACC-1001", "Alice Smith", "Savings", 500.0);
        BankAccount account2 = new BankAccount(); // Uses default constructor

        System.out.println("--- Initial Account Details ---");
        account1.displayAccountDetails();
        account2.displayAccountDetails();

        // 3. Update account2 details using setters
        System.out.println("\n--- Updating Account 2 Details ---");
        account2.setAccountHolder("Bob Jones");
        account2.setAccountType("Current");

        // 4. Test Valid Transactions
        System.out.println("\n--- Testing Valid Transactions ---");
        account1.deposit(200.0);
        account1.withdraw(150.0);

        // 5. Test Invalid Transactions (Handling Errors)
        System.out.println("\n--- Testing Invalid Transactions ---");
        account1.deposit(-50.0);     // Invalid deposit amount
        account1.withdraw(1000.0);   // Attempting to withdraw more than available balance

        // 6. Display final account details
        System.out.println("\n--- Final Account Details ---");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}
