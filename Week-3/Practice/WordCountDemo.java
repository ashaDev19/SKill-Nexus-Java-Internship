
package practice;

import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class WordCountDemo {

    public static void main(String[] args) {

        try {
            // Writing content into a file
            FileWriter writer = new FileWriter("words.txt");

            writer.write("Java is a powerful programming language");
            writer.close();

            // Reading the file
            File file = new File("words.txt");
            Scanner sc = new Scanner(file);

            int count = 0;

            while (sc.hasNext()) {
                sc.next();
                count++;
            }

            sc.close();

            System.out.println("Total number of words: " + count);
        }

        catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
