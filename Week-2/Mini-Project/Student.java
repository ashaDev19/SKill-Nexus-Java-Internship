
package miniproject;

public class Student extends User {

    // Constructor
    public Student(int userId, String name) {
        super(userId, name);
    }

    // Implementing abstract method
    @Override
    public void displayRole() {
        System.out.println("Role: Student");
    }
}
