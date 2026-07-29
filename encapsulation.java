class student{
    private String name;
    private int age;
    public void setname(String name){
        this.name=name;

    }
    public String getname(){
        return name;

    }
    public void setage(int age){
        this.age=age;

    }
    public int getage(){
        return age;

    }
}
public class encapsulation{
    public static void main(String [] args){
        student s =new student();
        s.setname("yarr");
        s.setage(19);
        System.out.println(s.getname());
        System.out.println(s.getage());
    }
}