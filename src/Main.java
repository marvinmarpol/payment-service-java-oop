import com.payment.PaymentService;
import com.payment.method.CreditCard;
import com.payment.method.CryptoPayment;
import com.payment.method.Paypal;
import com.payment.observer.EmailNotificationObserver;
import com.payment.observer.SMSNotificationObserver;
import com.payment.request.PaymentRequest;

// ============================================================================
// INTERVIEW TALKING POINTS:
// ============================================================================
// 1. OOP Principles:
//    - Encapsulation: Private fields, public methods
//    - Inheritance: PaymentMethod hierarchy
//    - Polymorphism: PaymentProcessor implementations
//    - Abstraction: Abstract classes and interfaces
//
// 2. SOLID Principles:
//    - S: Single Responsibility - Each class has one job
//    - O: Open/Closed - Can add new payment methods without modifying existing code
//    - L: Liskov Substitution - PaymentMethod subclasses can replace base class
//    - I: Interface Segregation - Small, focused interfaces
//    - D: Dependency Inversion - Depend on abstractions (interfaces)
//
// 3. Design Patterns:
//    - Strategy: Different payment processing strategies
//    - Factory: PaymentProcessorFactory creates processors
//    - Builder: PaymentRequest.Builder for complex object creation
//    - Observer: Payment notification system
//
// 4. Modern Java Features:
//    - Records (Java 16+): Immutable data classes
//    - Sealed classes (Java 17+): Controlled inheritance
//    - Pattern matching (Java 21+): Switch expressions
//    - Text blocks (Java 15+): Multi-line strings
//    - var keyword (Java 10+): Local variable type inference
//    - Stream API (Java 8+): Functional operations on collections
//    - Optional (Java 8+): Avoiding null references
//    - Default/static methods in interfaces (Java 8+)
// ============================================================================

public class Main {
    public static void main(String[] args) {
        // create payment service
        PaymentService service = new PaymentService();

        // add observers (Observer Pattern)
        service.addObserver(new EmailNotificationObserver());
        service.addObserver(new SMSNotificationObserver());

        // create payment methods
        var creditCard = new CreditCard("cc1", "John Doe", "4532123456789012", "123");
        var paypal = new Paypal("pp1", "Jane Smith", "jane@email.com");
        var crypto = new CryptoPayment("cp1", "Bob Johnson", "0x742d35Cc6634C0532925");

        // Modern: var keyword (Java 10+) - type inference
        var request1 = new PaymentRequest.Builder()
                .amount(150)
                .method(creditCard)
                .description("Product purchase")
                .invoiceId("INV-001")
                .addMetadata("customer_id: 12345")
                .build();

        var request2 = new PaymentRequest.Builder()
                .amount(2550)
                .method(paypal)
                .description("Service subscription")
                .build();

        var request3 = new PaymentRequest.Builder()
                .amount(100090)
                .method(crypto)
                .description("Crypto investment")
                .build();

        // process payments
        System.out.println("Processing payments...\n");
        service.processPayment(request1);
        service.processPayment(request2);
        service.processPayment(request3);

        // Modern: Text blocks and formatted string
        System.out.println("\n" + service.generateReport());

        // Modern: Stream API Showcase
        service.getTransactionsByPaymentType().forEach(
                (type, count) -> System.out.println("  " + type + ": " + count + " transaction(s)")
        );

    }
}