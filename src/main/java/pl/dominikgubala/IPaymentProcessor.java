package pl.dominikgubala;

/**
 * @author dominikgubala
 */
public interface IPaymentProcessor {
    void processPayment(double amount, String currency);
}