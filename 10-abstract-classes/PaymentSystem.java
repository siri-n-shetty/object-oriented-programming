abstract class Payment {
    private double amount;

    // Constructor
    public Payment(double amount) {
        this.amount = amount;
    }

    // Concrete Method which is common for all payment types
    public double getAmount() {
        return amount;
    }

    // Abstract Method which must be implemented by subclasses
    // Each payment method must implement this
    abstract void processPayment(); 
}

// Subclass: CreditCardPayment
class CreditCardPayment extends Payment {
    private String cardNumber;

    public CreditCardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    @Override
    void processPayment() {
        System.out.println("Processing credit card payment of $" + getAmount() + " using card: " + cardNumber);
    }
}

// Subclass: PayPalPayment
class PayPalPayment extends Payment {
    private String email;

    public PayPalPayment(double amount, String email) {
        super(amount);
        this.email = email;
    }

    @Override
    void processPayment() {
        System.out.println("Processing PayPal payment of $" + getAmount() + " for email: " + email);
    }
}

// Subclass: BankTransferPayment
class BankTransferPayment extends Payment {
    private String bankAccount;

    public BankTransferPayment(double amount, String bankAccount) {
        super(amount);
        this.bankAccount = bankAccount;
    }

    @Override
    void processPayment() {
        System.out.println("Processing bank transfer payment of $" + getAmount() + " to account: " + bankAccount);
    }
}

// Main Class
public class PaymentSystem {
    public static void main(String[] args) {
        // Create instances of different payment types
        Payment creditCardPayment = new CreditCardPayment(100.0, "1234-5678-9876-5432");
        Payment payPalPayment = new PayPalPayment(200.0, "user@example.com");
        Payment bankTransferPayment = new BankTransferPayment(300.0, "9876543210");

        // Process each payment
        creditCardPayment.processPayment();
        payPalPayment.processPayment();
        bankTransferPayment.processPayment();
    }
}

/*
Abstraction refers to the act of representing essential features 
without including the background details or explanations.

Even though it performs a lot of actions, 
it doesn't show us thr process.
It has hidden its process by showing us only the main things.

Amount, CardNumber, Email, BankAccount are private instance variables 
because we don't want to expose them to the outside world.
We want to hide the implementation details and 
show only the essential features of the object.

In this case, we are using an abstract class to achieve abstraction.
Using a private variable + a public getter (getAmount()) ensures that 
the amount can only be accessed through the method we provide.

If needed, we can add validation logic in getAmount() in the future.
This way, we can control how the amount is accessed and modified.

Why Abstraction?
It hides implementation details from the user.
Only essential details (processPayment) are exposed to the subclasses.
*/