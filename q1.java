package workshop4oodp;

public class q1 {
    static void recurse() { recurse(); }

    public static void main(String[] args) {
        // Exception: a problem a program can reasonably expect and recover from
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
        // Error: a serious JVM problem that should not normally be caught.
        // Caught here only to demonstrate the difference.
        try {
            recurse();
        } catch (StackOverflowError e) {
            System.out.println("Error occurred: StackOverflowError");
        }
    }
}
