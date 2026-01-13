package pl.dominikgubala;

/**
 * @author dominikgubala
 */
public class OrderService {
    private final IPaymentProcessor paymentProcessor;

    public OrderService(IPaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void placeOrder() {
        paymentProcessor.processPayment(100.0, "USD");
    }
}