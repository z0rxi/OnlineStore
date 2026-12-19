
// Defines how checkout processes a payment.
public interface PaymentMethod {
    // Returns the initial payment status.
    PaymentResult process();
}
