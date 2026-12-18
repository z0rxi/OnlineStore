
// Allows checkout to use either card payment or cash on delivery through the same interface.
public interface PaymentMethod {
    // Return the order's initial payment status after checkout validation.
    PaymentResult process();
}
