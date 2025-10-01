import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter numbers (type 'done' to finish):");
        while (true) {
            String token = sc.next();
            if (token.equalsIgnoreCase("done")) break;
            try {
                nums.add(Integer.parseInt(token));
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input, please enter a valid integer.");
            }
        }

        try {
            if (nums.isEmpty()) throw new ArithmeticException("List is empty, cannot compute average.");
            int sum = 0;
            for (int x : nums) sum += x;
            System.out.println("Average: " + (sum * 1.0 / nums.size()));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
