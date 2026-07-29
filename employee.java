abstract class animal{
    animal(){
        System.out.println("animal");

    }
    abstract void sound();
}
class dog extends animal{
    void sound(){
        System.out.println("bark");

    }
}
class cat extends animal{
    void sound(){
        System.out.println("mewow");

    }
}
public class employee{
    public static void main(String[] args){
dog d=new dog();
cat c=new cat();
d.sound();
c.sound();
    }
}