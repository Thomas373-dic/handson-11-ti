package latihan5_dip.bad;

public class FraudDetector {

    public boolean checkFraud(String cardNumber, double amount) {
        System.out.println("[FraudDetector] Checking fraud for amount: " + amount);

        // Dummy logic
        if (amount > 10000000) {
            System.out.println("[FraudDetector] FRAUD detected!!");
            return true;
        }

        System.out.println("[FraudDetector] No fraud detected");
        return false;
    }
}