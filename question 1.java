import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class EmptyStudentListException extends RuntimeException {
    public EmptyStudentListException(String msg) { super(msg); }
}

class StudentList {
    private final ArrayList<String> names = new ArrayList<>();

    public void addName(String name) {
        if (name != null && !name.trim().isEmpty()) names.add(name.trim());
    }
    public void removeName(String name) { names.remove(name); }
    public void displaySorted() {
        if (names.isEmpty()) throw new EmptyStudentListException("Student list is empty!");
        ArrayList<String> copy = new ArrayList<>(names);
        Collections.sort(copy);
        System.out.println("Sorted names: " + copy);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentList sl = new StudentList();

        while (true) {
            System.out.println("\n--- Student List Menu ---");
            System.out.println("1. Add name");
            System.out.println("2. Remove name");
            System.out.println("3. Display names (sorted)");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter name to add: ");
                    sl.addName(sc.nextLine());
                    break;
                case "2":
                    System.out.print("Enter name to remove: ");
                    sl.removeName(sc.nextLine());
                    break;
                case "3":
                    try {
                        sl.displaySorted();
                    } catch (EmptyStudentListException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case "4":
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try 1-4.");
            }
        }
    }
}
