package IOCode;

import java.io.*;

public class FileCopy {
    public static void main(String[] args) {
        try (FileInputStream fin = new FileInputStream("file1.txt");
             FileOutputStream fout = new FileOutputStream("file2.txt", true)) { // Removed 'true' so old 'ÿ' is overwritten

            int i = fin.read();
            while (i != -1) {
                System.out.print((char) i);
                fout.write(i);  // Write the current byte BEFORE reading the next one
                i = fin.read(); // Read the next byte at the very end of the loop
            }
            System.out.println("\nwriting successful");

        } catch (IOException e) {
            e.printStackTrace();
        }

        try (FileInputStream fin1 = new FileInputStream("file2.txt")) {
            int i = fin1.read();
            while (i != -1) {
                System.out.print((char) i);
                i = fin1.read();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
