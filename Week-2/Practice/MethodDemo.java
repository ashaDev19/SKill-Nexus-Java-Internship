
package practice;

// Parent class
class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Child class
class Dog extends Animal {

    // Method Overriding
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class MethodDemo {

    // Method Overloading
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        MethodDemo obj = new MethodDemo();

        System.out.println("Method Overloading:");
        System.out.println("Sum of two numbers: " + obj.add(10, 20));
        System.out.println("Sum of three numbers: " + obj.add(10, 20, 30));

        System.out.println("\nMethod Overriding:");

        Dog d = new Dog();
        d.sound();
    }
}
