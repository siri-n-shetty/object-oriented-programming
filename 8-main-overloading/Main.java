class Main {

    // Standard main method called by JVM
    public static void main(String[] args) {
        System.out.println("Standard main method");

        // Calling overloaded main methods explicitly
        main(10);
        main("Hello");
        main(5.5, 2.2);
    }

    // Overloaded main method with an int parameter
    public static void main(int a) {
        System.out.println("Overloaded main with int: " + a);
    }

    // Overloaded main method with a String parameter
    public static void main(String str) {
        System.out.println("Overloaded main with String: " + str);
    }

    // Overloaded main method with two double parameters
    public static void main(double a, double b) {
        System.out.println("Overloaded main with doubles: " + (a + b));
    }
}

/*
The main method in C++ cannot be overloaded like in Java.

C++ does not allow multiple definitions of main()

In Java, main() is a normal method that can be overloaded like any other method.

In C++, main() is not just a function; 
it is a special entry point recognized by the compiler and linker.

Having multiple definitions of main() 
results in a compilation error due to duplicate symbol definitions.

C++ Standard (ISO C++ Specification) mandates a single main() function

The C++ standard states that only one main function is allowed, with a fixed signature
*/