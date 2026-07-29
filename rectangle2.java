 class rectangle {
int length;
int width;
rectangle(int length,int width){
    this.length=length;
    this.width=width;
}  
}
public class rectangle2{
    public static void main(String [] args){
        rectangle r1=new rectangle(10,20);
    
   System.out.println("area of rectangle is:"+r1.length*r1.width);     
    }
}
