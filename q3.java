package workshop4oodp;

/*
 * Object
 *  └── Throwable
 *       ├── Error (unchecked): OutOfMemoryError, StackOverflowError
 *       └── Exception (checked)
 *            ├── IOException ── FileNotFoundException
 *            ├── SQLException
 *            └── RuntimeException (unchecked)
 *                 ├── ArithmeticException
 *                 ├── NullPointerException
 *                 ├── IllegalArgumentException ── NumberFormatException
 *                 └── IndexOutOfBoundsException ── ArrayIndexOutOfBoundsException
 */
public class q3 {
    static void show(Throwable t) {
        System.out.print(t.getClass().getSimpleName());
        for (Class<?> c = t.getClass().getSuperclass(); c != Object.class; c = c.getSuperclass())
            System.out.print(" -> " + c.getSimpleName());
        System.out.println();
    }

    public static void main(String[] args) {
        show(new StackOverflowError());
        show(new java.io.FileNotFoundException());
        show(new NumberFormatException());
        show(new ArrayIndexOutOfBoundsException());
    }
}
