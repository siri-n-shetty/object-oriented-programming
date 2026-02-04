// Base class Engineer (Single Inheritance)
class Engineer {
    String name;

    Engineer(String name) {
        this.name = name;
    }
}

// Interface 1: Developer role
interface Developer {
    void develop();
}

// Interface 2: Tester role
interface Tester {
    void test();
}

// Derived Class: MultiSkilledEngineer
// This class inherits from Engineer (Single Inheritance) and implements two interfaces (Multiple Inheritance via interfaces).
// This makes it an example of HYBRID INHERITANCE in Java.
class MultiSkilledEngineer extends Engineer implements Developer, Tester {
    MultiSkilledEngineer(String name) {
        super(name); // Calls the constructor of the Engineer class
    }

    // Implementing the develop() method from Developer interface
    public void develop() {
        System.out.println(name + " is developing software.");
    }

    // Implementing the test() method from Tester interface
    public void test() {
        System.out.println(name + " is testing software.");
    }
}

// Main class to test Hybrid Inheritance
public class Main {
    public static void main(String[] args){
        MultiSkilledEngineer eng = new MultiSkilledEngineer("Ram");

        eng.develop();  // Calls develop() from Developer interface
        eng.test();     // Calls test() from Tester interface
    }
}

/*
Hybrid Inheritance in Java:

Single Inheritance: MultiSkilledEngineer extends Engineer.
Multiple Inheritance via Interfaces: MultiSkilledEngineer implements Developer & Tester.

Since Java doesn't support multiple class inheritance, 
this combination achieves hybrid inheritance.
*/
