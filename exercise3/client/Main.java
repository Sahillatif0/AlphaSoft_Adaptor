package exercise3.client;

import exercise3.core.PaymentService;
import exercise3.integration.ConfirmPayIntegration;

public class Main {
    public static void main(String[] args) {
        PaymentService service = new ConfirmPayIntegration();
        PaymentClient client = new PaymentClient(service);
        client.makePayment(300.0);
    }
}
