package workshop4oodp;

public class q15 {
    static void level3() throws Exception { throw new Exception("Problem in level3"); }
    static void level2() throws Exception { level3(); }
    static void level1() throws Exception { level2(); }

    public static void main(String[] args) {
        try {
            level1();
        } catch (Exception e) {
            System.out.println("Caught in main: " + e.getMessage());
            e.printStackTrace();   // shows the path the exception travelled
        }
    }
}
