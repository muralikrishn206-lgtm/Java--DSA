// Base class
class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Student class extending Person
class Student extends Person {
    protected int rollNumber;
    protected String branch;

    public Student(String name, int age, int rollNumber, String branch) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.branch = branch;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
    }
}

// Graduate Student class extending Student
class GraduateStudent extends Student {
    private String specialization;
    private String thesisTopic;

    public GraduateStudent(String name, int age, int rollNumber, String branch, 
                           String specialization, String thesisTopic) {
        super(name, age, rollNumber, branch);
        this.specialization = specialization;
        this.thesisTopic = thesisTopic;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
        System.out.println("Thesis Topic: " + thesisTopic);
    }
}

public class CollegeManagement {
    public static void main(String[] args) {
        // Creating Person object
        System.out.println("=== Person ===");
        Person person = new Person("Raj Kumar", 45);
        person.display();

        System.out.println("\n=== Student ===");
        Student student = new Student("Priya Singh", 20, 101, "Computer Science");
        student.display();

        System.out.println("\n=== Graduate Student ===");
        GraduateStudent gradStudent = new GraduateStudent("Amit Patel", 25, 201, 
                                                           "Information Technology", 
                                                           "AI & Machine Learning", 
                                                           "Deep Learning for Image Recognition");
        gradStudent.display();
    }
}
