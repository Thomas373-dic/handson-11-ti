package latihan5_dip.bad;

public class CardValidator {

    public boolean validate(String cardNumber) {
        System.out.println("[CardValidator] Validating card: " + cardNumber);

        // Dummy validation
        if (cardNumber.startsWith("4")) {
            System.out.println("[CardValidator] Card is valid");
            return true;
        }

        System.out.println("[CardValidator] Invalid card");
        return false;
    }
}