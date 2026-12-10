
package practice;

public class Student {

    String name;
    int rollNumber;
    int marks;

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.name = "Asha";
        s1.rollNumber = 101;
        s1.marks = 90;

        s1.displayDetails();
    }
}
