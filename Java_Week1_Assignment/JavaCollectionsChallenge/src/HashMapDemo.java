import java.util.HashMap;
import java.util.Scanner;

public class HashMapDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, String> students = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== HASHMAP OPERATIONS =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Remove Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    students.put(roll, name);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students available!");
                    } else {
                        System.out.println("Student Details:");

                        for (Integer key : students.keySet()) {
                            System.out.println(
                                "Roll Number: " + key +
                                ", Name: " + students.get(key)
                            );
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number to search: ");
                    int searchRoll = sc.nextInt();

                    if (students.containsKey(searchRoll)) {
                        System.out.println(
                            "Student Name: " + students.get(searchRoll)
                        );
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Roll Number to update: ");
                    int updateRoll = sc.nextInt();
                    sc.nextLine();

                    if (students.containsKey(updateRoll)) {
                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        students.put(updateRoll, newName);

                        System.out.println("Student updated successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Roll Number to remove: ");
                    int removeRoll = sc.nextInt();

                    if (students.containsKey(removeRoll)) {
                        students.remove(removeRoll);
                        System.out.println("Student removed successfully!");
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 6:
                    System.out.println("Exiting HashMap Operations!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
