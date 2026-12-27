package workshop4oodp;

public class q17 {
    // Extends Exception, so it is checked
    static class InsufficientFundsException extends Exception {
        InsufficientFundsException(String m) { super(m); }
    }

    static void withdraw(double balance, double amount) throws InsufficientFundsException {
        if (amount > balance) throw new InsufficientFundsException("Insufficient funds");
        System.out.println("Remaining: " + (balance - amount));
    }

    public static void main(String[] args) {
        try {
            withdraw(500, 800);   // compiler requires try-catch or throws
        } catch (InsufficientFundsException e) {
            System.out.println("Checked: " + e.getMessage());
        }
        try {
            Object o = "text";
            Integer n = (Integer) o;   // unchecked: compiles without handling
        } catch (ClassCastException e) {
            System.out.println("Unchecked: ClassCastException");
        }
    }
}
