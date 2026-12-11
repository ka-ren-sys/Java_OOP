package banking;

public class Main {
    public static void main(String[] args) {
        // 1. Creating objects using constructors
        System.out.println("=== Creating Accounts ===");
        BankAccount account1 = new BankAccount(); // Default constructor
        BankAccount account2 = new BankAccount("ACC-1002", "Jane Doe", "Savings", 15000.0); // Parameterised constructor

        // 2. Modifying attributes on account1 using setters
        System.out.println("\n=== Updating Account 1 via Setters ===");
        account1.setAccountNumber("ACC-1001");
        account1.setAccountHolder("John Kamau");
        account1.setAccountType("Current");

        // 3. Accessing account information using getters
        System.out.println("\n=== Reading Details via Getters ===");
        System.out.println("Account 1 Holder: " + account1.getAccountHolder() + " | Balance: " + account1.getBalance());
        System.out.println("Account 2 Holder: " + account2.getAccountHolder() + " | Balance: " + account2.getBalance());

        // 4. Valid deposits and withdrawals
        System.out.println("\n=== Valid Transactions ===");
        account1.deposit(5000.0);
        account2.deposit(2500.0);
        account2.withdraw(4000.0);

        // 5. Handling invalid transactions & validation rules
        System.out.println("\n=== Testing Invalid Operations ===");
        account1.setAccountHolder("");           // Empty holder name
        account1.setAccountNumber("   ");        // Blank account number
        account1.deposit(-500.0);                // Negative deposit
        account2.withdraw(0);                    // Zero withdrawal
        account2.withdraw(50000.0);              // Overdraft (more than available balance)
        BankAccount badAccount = new BankAccount("ACC-1003", "Test User", "Savings", -1000.0); // Negative initial balance

        // Final summary
        System.out.println("\n=== Final Account Details ===");
        account1.displayAccountDetails();
        account2.displayAccountDetails();
    }
}