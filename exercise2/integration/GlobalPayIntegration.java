package exercise2.integration;

import exercise2.core.PaymentService;
import exercise2.external.GlobalPayService;

public class GlobalPayIntegration implements PaymentService {
    private GlobalPayService globalPayService;
    private String currency;

    public GlobalPayIntegration(String currency) {
        this.globalPayService = new GlobalPayService();
        this.currency = currency;
    }

    public GlobalPayIntegration() {
        this("USD");
    }

    @Override
    public boolean pay(double amount) {
        globalPayService.executeTransaction(currency, amount);
        return true;
    }
}
