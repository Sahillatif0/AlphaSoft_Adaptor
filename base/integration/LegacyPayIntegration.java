package base.integration;

import base.core.PaymentService;
import base.external.LegacyPayService;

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
