package workshop4oodp;

public class q24 {
    public static void main(String[] args) {
        String[] orders = {"100", "250", "oops", "50"};
        int total = 0, failed = 0;
        // One bad record is skipped instead of crashing the whole program
        for (String order : orders) {
            try {
                total += Integer.parseInt(order);
            } catch (NumberFormatException e) {
                failed++;
                System.out.println("Skipped invalid order: " + order);
            }
        }
        System.out.println("Total: " + total + ", failed: " + failed);
    }
}
