// Abstract class
abstract class Shape {
    // Abstract method (no body)
    abstract void draw();

    // Non-abstract method
    void displayInfo() {
        System.out.println("This is a shape.");
    }
}

// Derived class 1
class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a Circle");
    }
}

// Derived class 2
class Rectangle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

// Main class 
public class abstractionExample {
    public static void main(String[] args) {
        

        Shape circle = new Circle();
        Shape rectangle = new Rectangle();

        circle.displayInfo();
        circle.draw(); 

        rectangle.displayInfo();
        rectangle.draw(); 
    }
}
