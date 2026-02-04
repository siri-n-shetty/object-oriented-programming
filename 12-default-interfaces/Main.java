interface Animal {
    void makeSound(); // Abstract method

    default void eat() {
        System.out.println("Eating...");
    }

    static void description() {
        System.out.println("This is an Animal interface.");
    }
}

class Dog implements Animal {
    public void makeSound() {
        System.out.println("Dog barks!");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal.description();       // Calls static method from interface
        Animal dog = new Dog();
        dog.makeSound();            // Calls overridden method from Dog
        dog.eat();                  // Calls default method from interface (not overridden)
    }
}

/*
Default methods allow interfaces to have method implementations 
that subclasses can use without overriding.

In Dog, we did not override eat(), 
but the Dog object can still call eat() because it is inherited from the interface.

Static methods in interfaces belong to the interface itself, 
not to the implementing class.

They cannot be overridden.
They are called using the interface name.
static methods are not inherited by implementing classes
 */