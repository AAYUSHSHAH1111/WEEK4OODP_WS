package workshop4oodp;

public class q11 {
    public static void main(String[] args) {
        for (int d : new int[]{2, 0}) {
            try {
                System.out.println("Result: " + 10 / d);
            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("finally always runs");
            }
        }
    }
}
