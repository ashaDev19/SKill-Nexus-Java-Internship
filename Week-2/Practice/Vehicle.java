
package practice;

public class Vehicle {

    void start() {
        System.out.println("Vehicle is starting");
    }

    void stop() {
        System.out.println("Vehicle is stopping");
    }

    public static void main(String[] args) {

        Car c = new Car();

        c.start();
        c.display();
        c.stop();
    }
}

class Car extends Vehicle {

    void display() {
        System.out.println("This is a Car");
    }
}
