package workshop4oodp;

import java.io.*;

public class q5 {
    public static void main(String[] args) {
        // Checked: the compiler forces you to catch or declare it
        try {
            new FileReader("missing.txt").close();
        } catch (IOException e) {
            System.out.println("Checked: " + e.getClass().getSimpleName());
        }
        // Unchecked: the compiler does not force handling
        try {
            int[] a = new int[1];
            a[3] = 1;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Unchecked: " + e.getClass().getSimpleName());
        }
    }
}
