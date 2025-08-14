// Base class
class Animal {
    public void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

// Derived class 1
class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog barks");
    }
}

// Derived class 2
class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Cat meows");
    }
}


public class polyM {
    public static void main(String[] args) {
        
        Animal myAnimal = new Animal();
        Animal myDog = new Dog();
        Animal myCat = new Cat();

        myAnimal.makeSound(); 
        myDog.makeSound();    
        myCat.makeSound();    

        
        Animal[] animals = {myAnimal, myDog, myCat};
        for (Animal a : animals) {
            a.makeSound(); 
        }
    }
}
