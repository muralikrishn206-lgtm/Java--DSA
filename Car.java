// Example: Car Class
public class Car {
    // Attributes (properties)
    String brand;
    String color;
    int year;
    
    // Constructor
    public Car(String brand, String color, int year) {
        this.brand = brand;
        this.color = color;
        this.year = year;
    }
    
    // Methods
    public void drive() {
        System.out.println(color + " " + brand + " is driving!");
    }
    
    public void honk() {
        System.out.println("Beep! Beep!");
    }
    
    public void getDetails() {
        System.out.println("Brand: " + brand + ", Color: " + color + ", Year: " + year);
    }
    
    public static void main(String[] args) {
        // Creating car objects
        Car car1 = new Car("Toyota", "Red", 2020);
        Car car2 = new Car("Honda", "Blue", 2022);
        
        car1.getDetails();
        car1.drive();
        car1.honk();
        
        System.out.println();
        
        car2.getDetails();
        car2.drive();
        car2.honk();
    }
}
