import java.util.*;
public class hashmap{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        HashMap<Integer,String> students=new hashmap<>();
        students.put(1,"ya");
        students.put(2,"yan");
        students.put(3,"yar");
System.out.print(students);
System.out.println(students.get(1));

students.remove("ya");


    }

}
