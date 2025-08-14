// Parent class
class Vehicle {
    String brand = "Generic Vehicle";

    public void start() {
        System.out.println(brand + " is starting...");
    }

    public void stop() {
        System.out.println(brand + " has stopped.");
    }
}

class Car extends Vehicle {
    int wheels = 4;

    public void honk() {
        System.out.println("Car honks: Beep Beep!");
    }
}


class Bike extends Vehicle {
    int wheels = 2;

    public void kickStart() {
        System.out.println("Bike is kick-started.");
    }
}


public class inheritance {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.brand = "Toyota";
        myCar.start();
        myCar.honk();
        myCar.stop();

        System.out.println();

        Bike myBike = new Bike();
        myBike.brand = "Royal Enfield";
        myBike.start();
        myBike.kickStart();
        myBike.stop();
    }
}
