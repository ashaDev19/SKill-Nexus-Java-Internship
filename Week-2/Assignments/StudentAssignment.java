
package assignments;

public class StudentAssignment {

    // Private attributes
    private String name;
    private int rollNumber;
    private int marks;

    // Constructor
    StudentAssignment(String name, int rollNumber, int marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Student Details");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {

        StudentAssignment s =
            new StudentAssignment("Asha", 101, 90);

        s.displayDetails();
    }
}
