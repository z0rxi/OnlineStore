// Simulates a card payment that is marked as paid at checkout.
public class CardPayment implements PaymentMethod {
    @Override
    public PaymentResult process() {
        return PaymentResult.PAID;
    }

    @Override
    public String toString() {
        return "Card";
    }
}
