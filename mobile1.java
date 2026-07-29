class CollegeStudent {
    String name;
    int age;
    String major;
    double gpa;

    CollegeStudent(String name, int age, String major, double gpa) {
        this.name = name;
        this.age = age;
        this.major = major;
        this.gpa = gpa;
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Major: " + major);
        System.out.println("GPA: " + gpa);
    }
}

public class mobile1 {
    public static void main(String[] args) {
        CollegeStudent student1 = new CollegeStudent("Alice", 20, "Computer Science", 3.9);
        CollegeStudent student2 = new CollegeStudent("Bob", 22, "Business Administration", 3.6);

        System.out.println("--- College Student 1 ---");
        student1.displayInfo();

        System.out.println("\n--- College Student 2 ---");
        student2.displayInfo();
    }
}