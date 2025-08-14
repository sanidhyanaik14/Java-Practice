public class overloading {
    void add(int a, int b) {
        System.out.println("Sum (int): " + (a + b));
    }

    void add(double a, double b) {
        System.out.println("Sum (double): " + (a + b));
    }

    void add(String a, String b) {
        System.out.println("Concatenation: " + a + b);
    }

    public static void main(String[] args) {
        overloading obj = new overloading();
        obj.add(5, 10);
        obj.add(5.5, 2.5);
        obj.add("Hello ", "World");
    }
}
