package workshop4oodp;

public class q14 {
    public static void main(String[] args) {
        for (String s : new String[]{"0", "xyz"}) {
            try {
                System.out.println(10 / Integer.parseInt(s));
            } catch (ArithmeticException | NumberFormatException e) {
                System.out.println("Invalid value '" + s + "': " + e.getClass().getSimpleName());
            }
        }
    }
}
