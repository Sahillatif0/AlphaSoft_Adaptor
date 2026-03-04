package exercise3.external;

public class ConfirmPayService {
    public String processPayment(double amount) {
        return "TXN-OK :: Amount=" + amount;
    }
}
