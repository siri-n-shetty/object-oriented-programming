// Base Class
class Engineer {
    String name;
    int yearsOfExperience;

    Engineer(String name, int yearsOfExperience) {  // Constructor
        this.name = name;
        this.yearsOfExperience = yearsOfExperience;
    }

    void work() {   // Method
        System.out.println(name + " is working as an engineer with " + yearsOfExperience + " years of experience.");
    }
}

/*
Contains two instance variables: name and yearsOfExperience.
The constructor initializes these variables.
The work() method prints an engineer’s details.
 */

// Derived class (Software Engineer) (Inheriting from Engineer)
class SoftwareEngineer extends Engineer {
    String programmingLanguage;

    SoftwareEngineer(String name, int yearsOfExperience, String programmingLanguage) {
        // Calls the base class (Engineer) constructor
        super(name, yearsOfExperience);
        this.programmingLanguage = programmingLanguage;
    }

    void code() {
        System.out.println(name + " is coding in " + programmingLanguage);
    }
}

/*
Inherits name and yearsOfExperience from Engineer.
Has an extra attribute, programmingLanguage.
Calls the parent class constructor using super(name, yearsOfExperience);
Adds a new method code(), which prints the programming language.
 */

// Main class to test inheritance
public class SingleInheritance {
    public static void main(String[] args) {
        SoftwareEngineer softwareEngineer = new SoftwareEngineer("Ram", 5, "Java");
        softwareEngineer.work();
        softwareEngineer.code();
    }
}