package exercise5.client;

import exercise5.core.PaymentService;
import exercise5.integration.MockPayIntegration;

/**
 * Main class for Exercise 5.
 * Demonstrates using a mock payment service for testing purposes.
 */
public class Main {
    public static void main(String[] args) {
        PaymentService service = new MockPayIntegration();
        PaymentClient client = new PaymentClient(service);
        client.makePayment(500.0);
    }
}
