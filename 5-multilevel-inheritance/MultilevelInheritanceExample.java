// Base class
class Engineer {
    String name;

    Engineer(String name) {
        this.name = name;
    }

    void work() {
        System.out.println(name + " is working as a general engineer.");
    }
}

// Derived class
class SoftwareEngineer extends Engineer {
    String programmingLanguage;

    SoftwareEngineer(String name, String programmingLanguage) {
        super(name); // Call the constructor of the base class
        this.programmingLanguage = programmingLanguage;
    }

    void code() {
        System.out.println(name + " is coding in " + programmingLanguage + ".");
    }
}

// Further derived class
class FullStackEngineer extends SoftwareEngineer {
    String framework;

    FullStackEngineer(String name, String programmingLanguage, String framework) {
        super(name, programmingLanguage); // Call the constructor of the parent class
        this.framework = framework;
    }

    void designFrontend() {
        System.out.println(name + " is designing a frontend using " + framework + ".");
    }

    void manageBackend() {
        System.out.println(name + " is managing the backend in " + programmingLanguage + ".");
    }
}

// Main class
public class MultilevelInheritanceExample {
    public static void main(String[] args) {
        FullStackEngineer engineer = new FullStackEngineer("Ram", "Java", "React");

        // Call methods from all levels of the hierarchy
        engineer.work();                // From Engineer
        engineer.code();                // From SoftwareEngineer
        engineer.designFrontend();      // From FullStackEngineer
        engineer.manageBackend();       // From FullStackEngineer
    }
}

/*
Engineer  →  SoftwareEngineer  →  FullStackEngineer
(Base)        (Intermediate)       (Most Specialized)

This is Multilevel Inheritance because there is a chain of inheritance.
Each class extends another class, forming multiple levels of specialization.

A single chain of inheritance (one class inherits from another, forming a hierarchy).
FullStackEngineer extends SoftwareEngineer, which extends Engineer.
Methods & properties pass down the chain.

Real life analogy
A general engineer becomes a software engineer, 
and then further specializes as a full-stack engineer.
 */