class shape{
 void line(){
        System.out.println("line have degrees");

 }
 }   
class circle extends shape{
    @Override
    void line(){
        System.out.println("circle line have degrees");
    }
}
class rectangle extends shape{
    @Override
    void line(){
        System.out.println("rectangle line have degrees");
    }
}
public class hirarchical{
    public static void main(String[] args){
        rectangle r=new rectangle();
        r.line();
        circle c=new circle();        c.line();
        r.line();


    }
    
    
}