package exercise1.integration;

import exercise1.core.PaymentService;
import exercise1.external.CentPayService;

public class CentPayIntegration implements PaymentService {
    private CentPayService centPayService;

    public CentPayIntegration() {
        this.centPayService = new CentPayService();
    }

    @Override
    public boolean pay(double amount) {
        int cents = (int) (amount * 100);
        centPayService.processInCents(cents);
        return true;
    }
}
