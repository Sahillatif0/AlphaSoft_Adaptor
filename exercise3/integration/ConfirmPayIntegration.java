package exercise3.integration;

import exercise3.core.PaymentService;
import exercise3.external.ConfirmPayService;

public class ConfirmPayIntegration implements PaymentService {
    private ConfirmPayService confirmPayService;

    public ConfirmPayIntegration() {
        this.confirmPayService = new ConfirmPayService();
    }

    @Override
    public boolean pay(double amount) {
        String confirmation = confirmPayService.processPayment(amount);
        System.out.println("[AlphaSoft Log] Payment successful -> " + confirmation);
        return true;
    }
}
