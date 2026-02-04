// Parent Class (Superclass)
class Animal {
    // Method in the parent class
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Bird extends Animal{
    @Override
    void sound() {
        System.out.println("Bird chirps");
    }
}

class Cat extends Animal{
    void sound() {
        System.out.println("Cat meows");
    }
}

// Child Class (Subclass)
class Dog extends Animal {
    void Sound() {
        System.out.println("Dog barks");
    }
}

// class Fish extends Animal{
//     @Override
//     void Sound() {
//         System.out.println("Fish glub glub");
//     }
// }

public class Main {
    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.sound();         
        
        Dog dog = new Dog();
        dog.sound();            

        Animal ref = new Cat();
        ref.sound();  

        Animal ref2 = new Bird();
        ref2.sound();
    }
}

/*
Even without @Override, 
Java still overrides the method if the method signature matches — 
this is how runtime polymorphism works.

However, using @Override is a good practice as it helps to catch errors at compile time.

Let’s say you made a small typo: (as in Dog class)
void Sound() instead of void sound().
Without @Override, the compiler assumes it's a new method, not an override — 
no error is shown, but the polymorphism breaks.

With @Override, the compiler will throw an error, alerting you to the mistake.

@Override is not required for overriding to work, 
but it’s a best practice — like a safety net — to avoid subtle bugs.
*/