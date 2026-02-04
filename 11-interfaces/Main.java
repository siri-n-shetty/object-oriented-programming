interface Animal {
    void makeSound(); // Abstract method
}

class Dog implements Animal {
    public void makeSound() {
        System.out.println("Dog barks!");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.makeSound(); 
    }
}

/*
The Animal interface is defined with an abstract method makeSound().

Dog class implements the Animal interface and 
provides a concrete implementation for makeSound().

Interfaces in Java cannot have method implementations. (before Java 8).
Any class that implements an interface must override all of its methods.

This is Runtime Polymorphism (also called Dynamic Method Dispatch).
The method call dog.makeSound() invokes the overridden method in Dog, not in Animal,
*/