abstract class bank {
    int accountnumber;
    String custemername;
    double balance;
    bank(  int accountnumber,String custemername,double balance){
this. accountnumber=accountnumber;
this.custemername=custemername;
this.balance=balance;
    }  
    abstract void deposit(double amount); 
    
    abstract void withdraw(double amount);
     void checkbalance(){
        System.out.println("balance:"+balance);

     }
    void displaydetails(){
        System.out.println("account no:"+accountnumber);
        System.out.println("customer name:"+custemername);
        System.out.println("balance:"+balance);
    }
}
class savingsaccount extends bank{
    savingsaccount(int accountnumber,String custemername,double balance){
        super(accountnumber,custemername,balance);
    }
    void deposit(double amount){
        balance+=amount;
        System.out.println("deposited:"+amount);
    }
    void withdraw(double amount){
        if(amount<=balance){
            balance-=amount;
            System.out.println("withdrawn:"+amount);
        }else{
            System.out.println("insufficient balance");
        }
    }
}
