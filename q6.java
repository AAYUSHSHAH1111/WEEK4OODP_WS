package workshop4oodp;

import java.util.*;

public class q6 {
    static class NegativeNumberException extends Exception {
        NegativeNumberException(String m) { super(m); }
    }

    static void check(int n) throws NegativeNumberException {
        if (n < 0) throw new NegativeNumberException("Negative number: " + n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        try {
            int n = sc.nextInt();
            check(n);
            System.out.println("Accepted: " + n);
        } catch (InputMismatchException e) {
            System.out.println("That is not a valid integer.");
        } catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        }
    }
}
