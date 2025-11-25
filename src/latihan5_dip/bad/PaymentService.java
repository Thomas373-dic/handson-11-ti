package latihan5_dip.bad;

public class PaymentService {

    private CardValidator cardValidator;
    private FraudDetector fraudDetector;
    private PaymentGateway paymentGateway;
    private TransactionLogger transactionLogger;
    private NotificationSender notificationSender;

    public PaymentService() {
        // TIGHT COUPLING (Melanggar DIP)
        this.cardValidator = new CardValidator();
        this.fraudDetector = new FraudDetector();
        this.paymentGateway = new PaymentGateway();
        this.transactionLogger = new TransactionLogger();
        this.notificationSender = new NotificationSender();
    }

    public void processPayment(String cardNumber, double amount, String email) {

        System.out.println("\n=== Processing Payment (BAD) ===");

        if (!cardValidator.validate(cardNumber)) {
            System.out.println("Payment failed: Invalid card");
            return;
        }

        if (fraudDetector.checkFraud(cardNumber, amount)) {
            System.out.println("Payment blocked: Fraud detected");
            return;
        }

        String transactionId = paymentGateway.charge(cardNumber, amount);

        transactionLogger.log(transactionId, amount, "SUCCESS");

        notificationSender.sendNotification(
                email,
                "Payment Successful\nAmount: Rp " + amount
        );
    }
}