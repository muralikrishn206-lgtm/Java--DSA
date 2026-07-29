 class book1 {
    String title= "java programming";
    book1(String title){
        this.title=title;
    }
    void display(){
        System.out.println("book1:"+title);
    }
 }
 public class book2{
    public static void main(String[] args){
        book1 newbook=new book1("java programming");
        newbook.display();

    }
 }
