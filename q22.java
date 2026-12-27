package workshop4oodp;

import java.io.*;
import java.util.*;

public class q22 {
    public static void main(String[] args) {
        System.out.print("Enter filename: ");
        String name = new Scanner(System.in).nextLine();
        try (Scanner file = new Scanner(new File(name))) {
            while (file.hasNextLine()) System.out.println(file.nextLine());
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + name);
        }
    }
}
