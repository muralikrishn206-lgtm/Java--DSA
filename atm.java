import java.util.ArrayList;
import java.util.Scanner;

class account{
    int accountno;
    String accountholder;
    int age;
    double balance;
     int pin;
     account(int accountno, String accountholder, int age, double balance, int pin){
        this.accountno=accountno;
        this.accountholder=accountholder;
        this.age=age;
        this.balance=balance;
        this.pin=pin;
     }
     void deposit(double amount){
        balance+=amount;
        System.out.println("deposited amount:"+amount);

     }   
     void checkbalance(){
        System.out.println("current balance:"+balance);
     }
     void withdraw(double amount){
        if (amount<=balance) {
            balance-=amount;
            System.out.println("withdraw amount:"+amount);
        }else{
            System.out.println("innsufucc");


        }
            
      }
      void transfer(account receiver,double amount){
         if(amount<=balance){
            balance -=amount;
            receiver.balance +=amount;
            System.out.println("transfer succesfully");


         }else{
            System.out.println("transfer un succesfully");

         }
         
         }
         void details(){
            
            System.out.println("accountno:"+accountno);
            System.out.println("name:"+accountholder);
            System.out.println("age:"+age);
            System.out.println("balance:"+balance);


         }
      }
      public class atm {
      
         public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            ArrayList<account> accounts=new ArrayList<>();
            accounts.add(new account(11, "nani", 23, 50000, 1234));
            accounts.add(new account(12, "sree", 25, 5005678, 567));
            accounts.add(new account(13, "yarr", 24, 3000, 1111));
            System.out.println("enter account number");
            int accno=sc.nextInt();
            System.out.println("enter pin");
            int pin=sc.nextInt();
            account current=null;
            for(account a:accounts){
               if (a.accountno==accno && a.pin==pin){
                  current=a;
                  break;
               }
            }
            if(current !=null){
               System.out.println("login successful");
               int choice;
               do{
                  System.out.println("\n1.checkbalance");
                  System.out.println("2.deposit");
                  System.out.println("3.withdraw");
                  System.out.println("4.transfer");
                  System.out.println("5.details");
                  System.out.println("6.exit");
                  System.out.println("7.enter choice");
                  choice =sc.nextInt();
                  switch (choice) {
                     case 1:
                        current.checkbalance();

                        
                        break;
                        case 2:
                           System.out.println("enter amount:");
                           double d=sc.nextDouble();
                           current.deposit(d);
                           break;
                           case 3:
                              System.out.println("enter amount:");
                              double w=sc.nextDouble();
                              current.withdraw(w);
                              break;
                              case 4:
                                 System.out.println("enter recevier accountno:");
                                 int r=sc.nextInt();
                              System.out.println("enter amount");
                              double t=sc.nextDouble();
                              for(account a:accounts){
                                 if(a.accountno==r){
                                    current.transfer(a, t);
                                    break;
                                 }
                              }
                              break;
                              case 5:
                                 current.details();
                                 break;
                                 case 6:
                                 System.out.println("Thank you");
                                 break;



                  
                     default:
                       System.out.println("invalid choice"); 


                  }

} while (choice != 6);
            } else {
               System.out.println("invalid accno or pin");
            }
            sc.close();
         }








         }
      

        

     

