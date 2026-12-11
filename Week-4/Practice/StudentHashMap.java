
package practice;

import java.util.HashMap;
import java.util.Map;

public class StudentHashMap {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<Integer, String>();

        students.put(101, "Asha");
        students.put(102, "Priya");
        students.put(103, "Rahul");
        students.put(104, "Kavin");
        students.put(105, "Sneha");

        System.out.println("Student Details:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println("Roll Number: " + entry.getKey()
                    + ", Student Name: " + entry.getValue());
        }
    }
}
