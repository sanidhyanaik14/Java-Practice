// Class with encapsulation
class Person {
    // Private data members
    private String name;
    private int age;

    // Public getter method for name
    public String getName() {
        return name;
    }

    // Public setter method for name
    public void setName(String name) {
        this.name = name;
    }

    // Public getter method for age
    public int getAge() {
        return age;
    }

    // Public setter method for age
    public void setAge(int age) {
        if (age > 0) { 
            this.age = age;
        } else {
            System.out.println("Age must be positive!");
        }
    }
}


public class encapsulation {
    public static void main(String[] args) {
        Person person = new Person();

       
        person.setName("Sara");
        person.setAge(21);

        
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());

        
        person.setAge(-5); 
    }
}
