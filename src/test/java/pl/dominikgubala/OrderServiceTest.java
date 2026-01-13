package pl.dominikgubala;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

/**
 * @author dominikgubala
 */
public class OrderServiceTest {

    @Test
    void placeOrder_ShouldCallProcessPaymentWithCorrectParameters() {

        IPaymentProcessor mockProcessor = Mockito.mock(IPaymentProcessor.class);

        OrderService orderService = new OrderService(mockProcessor);
        orderService.placeOrder();

        Mockito
                .verify(mockProcessor, Mockito.times(1))
                .processPayment(100.0, "USD");
    }
}