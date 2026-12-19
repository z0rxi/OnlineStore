// Simulates card payments at checkout.
public class CardPayment implements PaymentMethod {
    // Marks the order as paid immediately.
    @Override
    public PaymentResult process() {
        return PaymentResult.PAID;
    }

    // Returns the payment name for the receipt.
    @Override
    public String toString() {
        return "Card";
    }
}
