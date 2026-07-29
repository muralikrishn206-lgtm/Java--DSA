 class student {
    String name;
    int age;
    student(String name,int age){
        this.name=name;
        this.age=age;
    }
    void     child obj = new child();
    parent obj1 = new parent();
    parent obj2 = new child();
    
    obj.display();   // prints "child class"
    obj1.display();  // prints "parent class"
    obj2.display();  // prints "child class"    child obj = new child();
    parent obj1 = new parent();
    parent obj2 = new child();
    
    obj.display();   // prints "child class"
    obj1.display();  // prints "parent class"
    obj2.display();  // prints "child class"display(){
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);

    }
 }
public class example1{
    public static void main(String[] args){
        student s1=new student("yarr",14);
        student s2=new student("taa",13);
        s1.display();
        s2.display();

    }
}




    

