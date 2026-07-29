class student {
    private int age;
    public void setage(int age){
        if(age>0){
            this.age=age;

        }
    }
public int getage(){
    return age;

}   
}
public class negativeage{
    public static void main(String[] args) {
        student s=new student();
        s.setage(45);
        System.out.println(s.getage());

    }

}