package exercise4.client;

import exercise4.core.PaymentService;
import exercise4.integration.LegacyPayIntegration;
import exercise4.integration.GlobalPayIntegration;

public class Main {
    public static void main(String[] args) {
        PaymentService legacyAdapter = new LegacyPayIntegration();
        PaymentClient client = new PaymentClient(legacyAdapter);
        client.makePayment(120.0);

        System.out.println("[System] Payment provider switched.");
        PaymentService globalAdapter = new GlobalPayIntegration("EUR");
        client.setPaymentService(globalAdapter);
        client.makePayment(120.0);
    }
}
