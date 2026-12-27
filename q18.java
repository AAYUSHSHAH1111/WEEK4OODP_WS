package workshop4oodp;

public class q18 {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String m) { super(m); }
    }

    static void verify(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age " + age + " is below 18");
        System.out.println("Age " + age + " is eligible");
    }

    public static void main(String[] args) {
        for (int age : new int[]{20, 15}) {
            try {
                verify(age);
            } catch (InvalidAgeException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
