import banking.BankAccount;

public class Main {
    public static void main(String[]args){
        System.out.println("Helllo,World!");
        System.out.println("Welcome to OOP!");
        BankAccount account1 = new BankAccount();
BankAccount account2 = new BankAccount();

System.out.println("First Account:");
account1.displayAccountDetails();

System.out.println("Second Account:");
account2.displayAccountDetails();
System.out.println("First Account Holder: " + account1.getAccountHolder());
System.out.println("Second Account Holder: " + account2.getAccountHolder());
account1.setAccountHolder("Mary Wanjiku");

System.out.println("Updated Account Details:");
account1.displayAccountDetails();
System.out.println("Making a deposit:");
account1.deposit(5000);

account1.displayAccountDetails();
System.out.println("Making a withdrawal:");
account1.withdraw(2000);

account1.displayAccountDetails();
System.out.println("Testing Invalid Transactions:");

account1.deposit(-1000);

account1.withdraw(500000);
    }
}
