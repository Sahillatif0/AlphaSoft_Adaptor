package exercise4.client;

import exercise4.core.PaymentService;

public class PaymentClient {
    private PaymentService paymentService;

    public PaymentClient(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void makePayment(double amount) {
        System.out.println("Client initiating payment...");
        boolean result = paymentService.pay(amount);
        if (result) {
            System.out.println("Payment completed successfully.");
        } else {
            System.out.println("Payment failed.");
        }
    }
}
