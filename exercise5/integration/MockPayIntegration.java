package exercise5.integration;

import exercise5.core.PaymentService;
import exercise5.external.MockPayService;

public class MockPayIntegration implements PaymentService {
    private MockPayService mockPayService;

    public MockPayIntegration() {
        this.mockPayService = new MockPayService();
    }

    @Override
    public boolean pay(double amount) {
        mockPayService.simulatePayment(amount);
        return true;
    }
}
