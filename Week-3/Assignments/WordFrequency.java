
package assignment;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class WordFrequency {

    public static void main(String[] args) {

        HashMap<String, Integer> frequency = new HashMap<>();

        try {
            Scanner sc = new Scanner(new FileReader("input.txt"));

            while (sc.hasNext()) {
                String word = sc.next().toLowerCase();

                frequency.put(word, frequency.getOrDefault(word, 0) + 1);
            }

            sc.close();

            FileWriter writer = new FileWriter("output.txt");

            for (String word : frequency.keySet()) {
                writer.write(word + " : " + frequency.get(word) + "\n");
            }

            writer.close();

            System.out.println("Word frequency counted successfully!");
            System.out.println("Output written to output.txt");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
