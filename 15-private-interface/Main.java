interface Animal {
    private void log(String message) {
        System.out.println("Log: " + message);
    }

    default void sleep() {
        log("Sleeping..."); // Private method used here
        System.out.println("Animal is sleeping.");
    }
}

class Dog implements Animal {}

public class Main {
    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.sleep(); 
    }
}

/*
This program demonstrates the use of private methods inside interfaces, 
a feature introduced in Java 9.

Private Methods in Interfaces
This method cannot be accessed directly by implementing classes or objects.
It is only used inside the interface itself, 
making it a helper method for default or static methods.

Default Methods in Interfaces
Default methods allow interfaces to provide concrete behavior.
The private method log() is used inside sleep() for code reusability.

The Dog class does not override sleep(), 
so it inherits the default implementation from Animal
*/