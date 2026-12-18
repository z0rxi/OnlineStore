// Marks the payment as pending until the seller records delivery.
public class CashOnDelivery implements PaymentMethod {
    @Override
    public PaymentResult process() {
        return PaymentResult.PENDING;
    }

    @Override
    public String toString() {
        return "Cash on delivery";
    }
}
