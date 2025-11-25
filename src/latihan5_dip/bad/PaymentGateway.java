package latihan5_dip.bad;

import java.util.UUID;

public class PaymentGateway {

    public String charge(String cardNumber, double amount) {
        System.out.println("[PaymentGateway] Charging " + amount + " to card: " + cardNumber);

        String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8);
        System.out.println("[PaymentGateway] Payment successful - Transaction ID: " + transactionId);

        return transactionId;
    }
}