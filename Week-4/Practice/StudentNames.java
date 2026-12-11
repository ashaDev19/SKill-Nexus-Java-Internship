
package practice;

import java.util.ArrayList;

public class StudentNames {

    public static void main(String[] args) {

        ArrayList<String> students = new ArrayList<String>();

        students.add("Asha");
        students.add("Priya");
        students.add("Rahul");
        students.add("Kavin");
        students.add("Sneha");

        System.out.println("Student Names:");

        for (String name : students) {
            System.out.println(name);
        }
    }
}
