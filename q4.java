package workshop4oodp;

public class q4 {
    public static void main(String[] args) {
        for (int test = 1; test <= 3; test++) {
            try {
                if (test == 1) System.out.println(5 / 0);
                if (test == 2) { int[] a = new int[2]; a[5] = 1; }
                String s = null;
                System.out.println(s.length());
            } catch (ArithmeticException e) {
                System.out.println("Arithmetic problem");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid array index");
            } catch (NullPointerException e) {
                System.out.println("Null reference used");
            }
        }
    }
}
