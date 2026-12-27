package workshop4oodp;

public class q20 {
    static void load() throws Exception {
        try {
            Integer.parseInt("bad");
        } catch (NumberFormatException e) {
            throw new Exception("Could not load settings", e);
        }
    }

    public static void main(String[] args) {
        try {
            load();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
