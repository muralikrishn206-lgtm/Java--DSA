import java.util.ArrayList;
class employee{
    String name;
    int employeeid;
    double salary;
    employee(String name,int employeeid,double salary){
        this.name=name;
        this.employeeid=employeeid;
        this.salary=salary;
    }
    void display(){
        System.out.println("Name:"+name);
        System.out.println("Employee ID:"+employeeid);
        System.out.println("Salary:"+salary);
    
 System.out.println("----------------");
    }
}
public class arrayemployee{
    public static void main(String []args){
        ArrayList<employee> employees=new ArrayList<>(2);
        employees.add(new employee("teja", 012, 12233));
        employees.add(new employee("tejaa", 013,1233456));
        
        for (employee e:employees){
            e.display();
        }
        for(employee e:employees){
            if(e.salary>12){
                e.display();
            }

        }
    }


    }
