package workshop4oodp;

import java.io.*;

public class q21 {
    public static void main(String[] args) {
        PrintWriter w = null;
        try {
            w = new PrintWriter(new FileWriter("log.txt"));
            w.println("Saved data");
            System.out.println("Data written");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            if (w != null) {
                w.close();   // a database Connection is closed the same way
                System.out.println("Resource closed");
            }
        }
    }
}
