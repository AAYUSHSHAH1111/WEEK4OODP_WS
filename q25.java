package workshop4oodp;

public class q25 {
    // throw: a statement that actually raises one exception object
    static void useThrow(int x) {
        if (x < 0) throw new IllegalArgumentException("Negative value (throw)");
    }

    // throws: a declaration in the method header that the method may pass one on
    static void useThrows() throws InterruptedException {
        Thread.currentThread().interrupt();
        Thread.sleep(10);
    }

    public static void main(String[] args) {
        try {
            useThrow(-1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        try {
            useThrows();
        } catch (InterruptedException e) {
            System.out.println("Declared with throws, handled by caller");
        }
    }
}
