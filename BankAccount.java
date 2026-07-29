// Example: Bank Account Class
public class BankAccount {
    // Attributes
    String accountHolder;
    double balance;
    
    // Constructor
    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }
    
    // Methods
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: $" + amount);
    }
    
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }
    
    public void checkBalance() {
        System.out.println(accountHolder + "'s balance: $" + balance);
    }
    
    public static void main(String[] args) {
        // Creating objects
        BankAccount account1 = new BankAccount("John", 1000);
        BankAccount account2 = new BankAccount("Sarah", 500);
        
        System.out.println("--- Account 1 ---");
        account1.checkBalance();
        account1.deposit(500);
        account1.withdraw(200);
        account1.checkBalance();
        
        System.out.println("\n--- Account 2 ---");
        account2.checkBalance();
        account2.deposit(1000);
        account2.withdraw(100);
        account2.checkBalance();
    }
}
