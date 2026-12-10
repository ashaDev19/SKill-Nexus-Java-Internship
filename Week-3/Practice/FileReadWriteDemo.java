
package practice;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileReadWriteDemo {

    public static void main(String[] args) {

        try {
            // Writing data into a file
            FileWriter writer = new FileWriter("sample.txt");

            writer.write("Welcome to Java File Handling!");
            writer.close();

            System.out.println("Data written successfully.");

            // Reading data from the file
            FileReader reader = new FileReader("sample.txt");

            int ch;

            System.out.println("File Content:");

            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }

            reader.close();

        }
        catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
