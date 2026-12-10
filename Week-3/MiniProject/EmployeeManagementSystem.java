
package miniproject;

import java.io.*;
import java.util.*;

public class EmployeeManagementSystem {

    static ArrayList<Employee> employees = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static void addEmployee() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Employee e : employees) {
                if (e.id == id) {
                    System.out.println("Employee ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            if (id <= 0 || salary < 0 || name.isBlank()
                    || department.isBlank()) {
                throw new IllegalArgumentException("Invalid employee details!");
            }

            employees.add(new Employee(id, name, department, salary));

            System.out.println("Employee added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Enter numbers for ID and salary.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void displayEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employee records found!");
            return;
        }

        for (Employee e : employees) {
            System.out.println("--------------------");
            e.display();
        }
    }

    static void saveEmployees() {
        try {
            FileWriter writer = new FileWriter("employees.txt");

            for (Employee e : employees) {
                writer.write(e.id + "," + e.name + ","
                        + e.department + "," + e.salary + "\n");
            }

            writer.close();

            System.out.println("Employee records saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving employee records!");
        }
    }

    static void loadEmployees() {
        try {
            File file = new File("employees.txt");

            if (!file.exists()) {
                System.out.println("No saved employee records found!");
                return;
            }

            Scanner fileReader = new Scanner(file);
            employees.clear();

            while (fileReader.hasNextLine()) {
                String[] data = fileReader.nextLine().split(",");

                if (data.length == 4) {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String department = data[2];
                    double salary = Double.parseDouble(data[3]);

                    employees.add(new Employee(id, name, department, salary));
                }
            }

            fileReader.close();

            System.out.println("Employee records loaded successfully!");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading employee records!");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Save Employees");
            System.out.println("4. Load Employees");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        displayEmployees();
                        break;

                    case 3:
                        saveEmployees();
                        break;

                    case 4:
                        loadEmployees();
                        break;

                    case 5:
                        System.out.println("Exiting Employee Management System...");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu number!");
                choice = 0;
            }

        } while (choice != 5);

        sc.close();
    }
}
