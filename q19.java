package workshop4oodp;

import java.util.*;

public class q19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter a positive number: ");
            if (!sc.hasNextLine()) return;
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n <= 0) throw new IllegalArgumentException("Number must be positive");
                System.out.println("Thank you: " + n);
                return;
            } catch (NumberFormatException e) {
                System.out.println("That is not a whole number. Try again.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + ". Try again.");
            }
        }
    }
}
