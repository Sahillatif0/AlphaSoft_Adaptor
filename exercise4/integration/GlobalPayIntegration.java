package exercise4.integration;

import exercise4.core.PaymentService;
import exercise4.external.GlobalPayService;

public class GlobalPayIntegration implements PaymentService {
    private GlobalPayService globalPayService;
    private String currency;

    public GlobalPayIntegration(String currency) {
        this.globalPayService = new GlobalPayService();
        this.currency = currency;
    }

    @Override
    public boolean pay(double amount) {
        globalPayService.executeTransaction(currency, amount);
        return true;
    }
}
