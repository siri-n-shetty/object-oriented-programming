class Main {
    // Method to add two integers
    int add(int a, int b) {
        System.out.println("int, int");
        return a + b;
    }

    // Method to add three integers
    int add(int a, int b, int c) {
        System.out.println("int, int, int");
        return a + b + c;
    }

    // Method to add two double values
    double add(double a, double b) {
        System.out.println("double, double");
        return a + b;
    }

    // Method to add an int and a double
    double add(int a, double b) {
        System.out.println("int, double");
        return a + b;
    }

    // Method to concatenate two strings
    String add(String a, String b) {
        return a + b;
    }

    public static void main(String[] args) {
        Main obj = new Main();

        // Calling overloaded methods
        System.out.println("Sum of two integers: " + obj.add(5, 10) + "\n");
        System.out.println("Sum of three integers: " + obj.add(5, 10, 15) + "\n");
        System.out.println("Sum of two doubles: " + obj.add(5.5, 10.5) + "\n");
        System.out.println("Sum of int and double: " + obj.add(5, 10.5) + "\n");
        System.out.println("Concatenation of two strings: " + obj.add("Hello, ", "World!"));
    }
}

// The compiler selects the appropriate method to call based on the number and type of arguments provided.