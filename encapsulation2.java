class bankaccount {
    private String accountholdername;
    private double balance;

    public void setAccountHolderName(String accountholdername) {
        this.accountholdername = accountholdername;
    }

    public String getAccountHolderName() {
        return accountholdername;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class encapsulation2 {
    public static void main(String[] args) {
        bankaccount acc = new bankaccount();
        acc.setAccountHolderName("vaaa");
        acc.deposit(4568899);
        acc.withdraw(12345);
        System.out.println(acc.getAccountHolderName());
        System.out.println(acc.getBalance());
    }
}
