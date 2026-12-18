import java.util.Queue;
import java.util.LinkedList;
import java.util.Scanner;

public class QueueDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Queue<String> students = new LinkedList<>();

        int choice;

        do {
            System.out.println("\n===== QUEUE OPERATIONS =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. View Front Student");
            System.out.println("4. Display Queue");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    students.add(name);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (!students.isEmpty()) {
                        String removedStudent = students.remove();

                        System.out.println(
                            removedStudent + " removed from queue!"
                        );
                    } else {
                        System.out.println("Queue is empty!");
                    }
                    break;

                case 3:
                    if (!students.isEmpty()) {
                        System.out.println(
                            "Front Student: " + students.peek()
                        );
                    } else {
                        System.out.println("Queue is empty!");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("Queue is empty!");
                    } else {
                        System.out.println("Students in Queue: " + students);
                    }
                    break;

                case 5:
                    System.out.println("Exiting Queue Operations!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
