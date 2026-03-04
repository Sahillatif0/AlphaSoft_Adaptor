package exercise4.integration;

import exercise4.core.PaymentService;
import exercise4.external.LegacyPayService;

public class LegacyPayIntegration implements PaymentService {
    private LegacyPayService legacyPayService;

    public LegacyPayIntegration() {
        this.legacyPayService = new LegacyPayService();
    }

    @Override
    public boolean pay(double amount) {
        legacyPayService.makePayment(amount);
        return true;
    }
}
