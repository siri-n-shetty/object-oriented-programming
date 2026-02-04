interface Developer {
    void develop();
    // abstract method for implementing code
}
// Introduces a developer role that engineers can implement 
// The method develop() must be implemented by the class that implements the Developer interface
// Interfaces do not have any constructors or instance variables

interface Tester {
    void test();
}

// Class implementing two interfaces 
class MultiSkilledEngineer implements Developer, Tester {
    // Implemst the method from the Developer interface
    public void develop() {
        System.out.println("Developing software.");
    }

    public void test() {
        System.out.println("Testing software.");
    }
}
// MultiSkilledEngineer implements the Developer interface (to add multiple inheritance behavior).
// Implements the develop() method from the Developer interface.

public class Main {
    public static void main(String[] args) {
        MultiSkilledEngineer se = new MultiSkilledEngineer();
        se.develop();  
        se.test();  
    }
}

/*
Single Inheritance:
MultiSkilledEngineer inherits from Engineer.

Interface Implementation (Multiple Inheritance Behavior):
MultiSkilledEngineer implements Developer and Tester, adding extra functionality.
 */