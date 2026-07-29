import java.util.Scanner;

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
}

public class student {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        CollegeStudent[] students = new CollegeStudent[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for student " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Major: ");
            String major = scanner.nextLine();
            System.out.print("GPA: ");
            double gpa = scanner.nextDouble();
            scanner.nextLine();

            students[i] = new CollegeStudent(name, age, major, gpa);
        }

        System.out.println("\n--- Student Information ---");
        for (int i = 0; i < n; i++) {
            CollegeStudent s = students[i];
            System.out.println("Student " + (i + 1) + ": Name=" + s.name + ", Age=" + s.age + ", Major=" + s.major + ", GPA=" + s.gpa);
        }

        scanner.close();
    }
}
