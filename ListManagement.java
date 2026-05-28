import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ListManagement {
    public static void main(String[] args) {
        ArrayList<String> student = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n---Student List Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Update Student");
            System.out.println("4. Display Students");
            System.out.println("5. Search Student");
            System.out.println("6. Sort Students");
            System.out.println("7. Exit Program");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: // Add
                    System.out.println("Enter Student Name to add: ");
                    String addname = sc.nextLine();
                    student.add(addname);
                    System.out.println(addname + " added!");
                    break;

                case 2: // Remove
                    System.out.println("Enter Student Name to remove: ");
                    String removeName = sc.nextLine();
                    if (student.remove(removeName)) {
                        System.out.println(removeName + "removed!");
                    } else {
                        System.out.println("Not found!");
                    }
                    break;

                case 3: // Update
                    System.out.println("Enter Old name: ");
                    String oldName = sc.nextLine();
                    System.out.println("Enter New name: ");
                    String newName = sc.nextLine();
                    int index = student.indexOf(oldName);
                    if (index != -1) {
                        student.set(index, newName);
                        System.out.println("Updated!");
                    } else {
                        System.out.println("Not found!");
                    }
                    break;

                case 4: // Display
                    if (student.isEmpty()) {
                        System.out.println("Empty List!");
                    } else {
                        for (int i = 0; i < student.size(); i++) {
                            System.out.println(i + "." + student.get(i));
                        }
                    }
                    break;

                case 5: // Search
                    System.out.println("Enter Student Name to search: ");
                    String searchName = sc.nextLine();
                    if (student.contains(searchName)) {
                        System.out.println("Found at index: " + student.indexOf(searchName));
                    } else {
                        System.out.println("Not found!");
                    }
                    break;

                case 6: // Sort
                    Collections.sort(student);
                    System.out.println("Sorted! Displayig:");
                    for (int i = 0; i < student.size(); i++) {
                        System.out.println(i + "." + student.get(i));
                    }
                    break;

                case 0:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 0);
        sc.close();
    }
}
