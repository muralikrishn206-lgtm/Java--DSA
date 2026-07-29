 class parent {
    void display(){
        System.out.println("parent class");
    }  
}
class child extends parent{
    void display(){
        System.out.println("child class");
    }
}
public class mainin{
    public static void main(String[] args) {
        child obj =new child();
        parent obj1=new parent();

        obj.display();
        obj1.display();
        parent obj2 = new child();
        obj2.display();
    }
}