package workshop4oodp;

import java.util.*;

public class q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        try {
            int marks = sc.nextInt();
            if (marks < 0 || marks > 100)
                throw new IllegalArgumentException("Marks must be between 0 and 100");
            System.out.println("Marks: " + marks);
        } catch (InputMismatchException e) {
            System.out.println("Please enter a whole number.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
