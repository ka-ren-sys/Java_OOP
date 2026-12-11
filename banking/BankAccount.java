package banking;

public class BankAccount {
    // Private attributes for encapsulation
    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // 1. Default constructor
    public BankAccount() {
        this.accountNumber = "UNKNOWN";
        this.accountHolder = "Unnamed Holder";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // 2. Parameterised constructor with validation
    public BankAccount(String accountNumber, String accountHolder, String accountType, double initialBalance) {
        setAccountNumber(accountNumber);
        setAccountHolder(accountHolder);
        setAccountType(accountType);

        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            System.out.println("Invalid initial balance (" + initialBalance + "). Setting balance to 0.0.");
            this.balance = 0.0;
        }
    }

    // 3. Getters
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

    // 4. Appropriate setters with validation (No setBalance to protect funds)
    public void setAccountNumber(String accountNumber) {
        if (accountNumber != null && !accountNumber.trim().isEmpty()) {
            this.accountNumber = accountNumber;
        } else {
            System.out.println("Error: Account number cannot be empty.");
        }
    }

    public void setAccountHolder(String accountHolder) {
        if (accountHolder != null && !accountHolder.trim().isEmpty()) {
            this.accountHolder = accountHolder;
        } else {
            System.out.println("Error: Account holder name cannot be empty.");
        }
    }

    public void setAccountType(String accountType) {
        if (accountType != null && (accountType.equalsIgnoreCase("Savings") || accountType.equalsIgnoreCase("Current"))) {
            this.accountType = accountType;
        } else {
            System.out.println("Error: Account type must be 'Savings' or 'Current'.");
        }
    }

    // 5. Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited " + amount + " into " + accountNumber + ". New balance: " + balance);
        } else {
            System.out.println("Invalid deposit (" + amount + "): Deposit amount must be positive.");
        }
    }

    // 6. Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal (" + amount + "): Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds for " + accountNumber + ": Cannot withdraw " + amount + " (Available: " + balance + ").");
        } else {
            balance -= amount;
            System.out.println("Withdrew " + amount + " from " + accountNumber + ". New balance: " + balance);
        }
    }

    // 7. Display account details
    public void displayAccountDetails() {
        System.out.println("------------------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance        : " + balance);
        System.out.println("------------------------------------");
    }
}