// Tracks cash due when an order arrives.
public class CashOnDelivery implements PaymentMethod {
    // Leaves payment pending until delivery.
    @Override
    public PaymentResult process() {
        return PaymentResult.PENDING;
    }

    // Returns the payment name for the receipt.
    @Override
    public String toString() {
        return "Cash on delivery";
    }
}
