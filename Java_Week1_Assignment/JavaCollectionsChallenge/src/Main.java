import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== ARRAYLIST OPERATIONS =====");
            System.out.println("1. Add Name");
            System.out.println("2. View Names");
            System.out.println("3. Remove Name");
            System.out.println("4. Update Name");
            System.out.println("5. Search Name");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    names.add(name);

                    System.out.println("Name added successfully!");
                    break;

                case 2:
                    if (names.isEmpty()) {
                        System.out.println("List is empty!");
                    } else {
                        System.out.println("Names: " + names);
                    }
                    break;

                case 3:
                    System.out.print("Enter name to remove: ");
                    String removeName = sc.nextLine();

                    if (names.remove(removeName)) {
                        System.out.println("Name removed successfully!");
                    } else {
                        System.out.println("Name not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter index to update: ");
                    int index = sc.nextInt();
                    sc.nextLine();

                    if (index >= 0 && index < names.size()) {
                        System.out.print("Enter new name: ");
                        String newName = sc.nextLine();

                        names.set(index, newName);

                        System.out.println("Name updated successfully!");
                    } else {
                        System.out.println("Invalid index!");
                    }
                    break;

                case 5:
                    System.out.print("Enter name to search: ");
                    String searchName = sc.nextLine();

                    if (names.contains(searchName)) {
                        System.out.println("Name found!");
                    } else {
                        System.out.println("Name not found!");
                    }
                    break;

                case 6:
                    System.out.println("Exiting ArrayList Operations!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
