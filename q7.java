package workshop4oodp;

public class q7 {
    public static void main(String[] args) {
        String[] inputs = {"2", "0", "abc"};
        for (String s : inputs) {
            try {
                System.out.println("Result: " + 100 / Integer.parseInt(s));
            } catch (NumberFormatException e) {
                System.out.println("Not a number: " + s);
            } catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero");
            } catch (Exception e) {   // general catch must come last
                System.out.println("Other: " + e);
            }
        }
    }
}
