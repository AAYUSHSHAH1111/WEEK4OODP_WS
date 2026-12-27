package workshop4oodp;

import java.io.*;

public class q10 {
    static void readFile(String name) throws IOException {
        try (BufferedReader r = new BufferedReader(new FileReader(name))) {
            System.out.println(r.readLine());
        }
    }

    public static void main(String[] args) {
        try {
            readFile("missing.txt");
        } catch (IOException e) {
            System.out.println("Handled in caller: " + e.getMessage());
        }
    }
}
