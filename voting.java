import java.util.*;
public class voting{
public static void main(String[] args) {
    Scanner sc=new Scanner(
        System.in);
        HashMap<String,Integer> votes=new HashMap<>();
        while(true){
            System.out.println("\n1.vote 2.display 3.exit");
            System.out.println("enter your choice");
            int choice =sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("enter the candiate name");
                    String name=sc.nextLine();
                    if (votes.containsKey(name)) {
                        votes.put(name,votes.get(name)+1);

                        
                    }else{
                        votes.put(name,1);

                    }
                    System.out.println("vote addeed");
                    
                    break;
                    case 2:
                        System.out.println("\nvoting results");
                        for(Map.Entry<String,Integer> entry:votes.entrySet()){
                            System.out.println(entry.getKey()+"="+ entry.getValue());
                        }
                        break;
                    case 3:
                        System.exit(0);

            
                default:
                    System.out.println("invalid choice");
                    break;
            }

        }

}
}
