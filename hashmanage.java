import java.util.*;

public class hashmanage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> students = new HashMap<>();

        while (true) {
            System.out.println("\n1. add  2. search  3. delete  4. display  5. exit");
            System.out.println("Enter your choice:");
            if (!sc.hasNextInt()) {
                sc.next();
                System.out.println("Please enter a number between 1 and 5.");
                continue;
            }
            int choice = sc.nextInt();

            switch (choice) {
                case 1: // add
                    System.out.println("Enter id:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter name:");
                    String name = sc.nextLine();
                    students.put(id, name);
                    System.out.println("Added: " + id + " -> " + name);
                    break;
                case 2: // search
                    System.out.println("Enter id to search:");
                    id = sc.nextInt();
                    String found = students.get(id);
                    if (found != null) {
                        System.out.println("Found: " + id + " -> " + found);
                    } else {
                        System.out.println("No entry with id " + id);
                    }
                    break;
                case 3: // delete
                    System.out.println("Enter id to delete:");
                    id = sc.nextInt();
                    if (students.remove(id) != null) {
                        System.out.println("Deleted entry with id " + id);
                    } else {
                        System.out.println("No entry with id " + id);
                    }
                    break;
                case 4: // display
                    if (students.isEmpty()) {
                        System.out.println("No entries to display.");
                    } else {
                        System.out.println("All entries:");
                        for (Map.Entry<Integer, String> e : students.entrySet()) {
                            System.out.println(e.getKey() + " -> " + e.getValue());
                        }
                    }
                    break;
                case 5: // exit
                    System.out.println("Exiting.");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please select 1-5.");
            }
        }
    }
}