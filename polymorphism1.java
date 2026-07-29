abstract class bankaccount {
    double balance;
    bankaccount(double balance){
        this.balance=balance;

    }
    abstract double  calculateinterset();
}

class Savingsaccount extends bankaccount{
    Savingsaccount(double balance){
        super(balance);
    }

    @Override
    double calculateinterset(){
        return balance * 0.04; // 4% interest as example
    }

}
class  currentaccount extends bankaccount{
    currentaccount(double balance){
    super(balance);
    }

@Override
double calculateinterset(){
    return balance * 0; // 0% interest for current account
}
}
class  fixeddepositaccount extends bankaccount{
    fixeddepositaccount(double balance){
    super(balance);
    }

@Override
double calculateinterset(){
    return balance * 0.06; // 6% annual interest for fixed deposit account
}

}

public class polymorphism1 {
    public static void main(String[] args) {
        bankaccount[] accounts = new bankaccount[] {
            new Savingsaccount(1000),
            new currentaccount(2000),
            new fixeddepositaccount(5000)
        };

        for (bankaccount a : accounts) {
            System.out.println(a.getClass().getSimpleName() + " - Balance: " + a.balance + ", Interest: " + a.calculateinterset());
        }
    }
}





 