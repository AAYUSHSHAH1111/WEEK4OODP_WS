package workshop4oodp;

import java.io.*;
import java.nio.file.*;

public class q13 {
    public static void main(String[] args) {
        try {
            Path p = Files.writeString(Path.of("sample.txt"), "Hello\nJava\n");
            // The reader is closed automatically, even if an exception occurs
            try (BufferedReader r = Files.newBufferedReader(p)) {
                String line;
                while ((line = r.readLine()) != null) System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
