public class staticExample {
    static int count = 0; // static variable

    static void increment() { // static method
        count++;
    }

    public static void main(String[] args) {
        staticExample.increment();
        staticExample.increment();
        System.out.println("Count: " + staticExample.count);
    }
}
