package workshop4oodp;

public class q12 {
    static String test(int d) {
        try {
            int r = 10 / d;
            return "returned from try: " + r;
        } catch (ArithmeticException e) {
            return "returned from catch";
        } finally {
            System.out.println("finally runs before the method returns");
        }
    }

    public static void main(String[] args) {
        System.out.println(test(2));
        System.out.println(test(0));
    }
}
