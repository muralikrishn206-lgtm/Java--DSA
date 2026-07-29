class employee{
    String name;
    double salary;
    employee(String name, double salary){
        this.name=name;
        this.salary=salary;
    }
    void display(){
        System.out.println("Name:"+name);
        System.out.println("Salary:"+salary);
    }
}
class manager extends employee{
    manager(String name, double salary){
        super(name, salary);
    }
    void display(){
        super.display();
        System.out.println("Manager-specific information");
    }
}
public class person{
    public static void main(String[] args){
        manager obj=new manager( "john", 90000 );
        employee obj1=new employee("doe", 50000);
        obj.display();
        obj1.display();
    }
}
