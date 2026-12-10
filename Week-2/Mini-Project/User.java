
package miniproject;

public abstract class User {

    // Private attributes
    private int userId;
    private String name;

    // Constructor
    public User(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    // Getter methods
    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    // Abstract method
    public abstract void displayRole();

    // Display user details
    public void displayUser() {
        System.out.println("User ID: " + userId);
        System.out.println("Name: " + name);
    }
}
