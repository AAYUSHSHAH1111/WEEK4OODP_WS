package workshop4oodp;

public class q16 {
    static void process() {
        try {
            Integer.parseInt("ten");
        } catch (NumberFormatException e) {
            System.out.println("Logged in process()");
            throw e;   // pass it on to the caller
        }
    }

    public static void main(String[] args) {
        try {
            process();
        } catch (NumberFormatException e) {
            System.out.println("Handled again in main: " + e.getMessage());
        }
    }
}
