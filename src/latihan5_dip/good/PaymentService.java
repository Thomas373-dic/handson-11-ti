package latihan5_dip.good;

public class PaymentService {

    private final CardValidator cardValidator;
    private final FraudDetector fraudDetector;
    private final PaymentGateway paymentGateway;
    private final TransactionLogger transactionLogger;
    private final NotificationSender notificationSender;

    // Constructor injection (DIP)
    public PaymentService(
            CardValidator cardValidator,
            FraudDetector fraudDetector,
            PaymentGateway paymentGateway,
            TransactionLogger transactionLogger,
            NotificationSender notificationSender
    ) {
        this.cardValidator = cardValidator;
        this.fraudDetector = fraudDetector;
        this.paymentGateway = paymentGateway;
        this.transactionLogger = transactionLogger;
        this.notificationSender = notificationSender;
    }

    public void processPayment(String cardNumber, double amount, String recipient) {

        System.out.println("\n=== Processing Payment ===");

        // VALIDATION
        if (!cardValidator.validate(cardNumber)) {
            System.out.println("PAYMENT FAILED: Invalid card");
            return;
        }

        // FRAUD CHECK
        if (fraudDetector.checkFraud(cardNumber, amount)) {
            System.out.println("PAYMENT FAILED: Fraud detected");
            return;
        }

        // CHARGE CARD
        String txnId = paymentGateway.charge(cardNumber, amount);

        // LOG TRANSACTION
        transactionLogger.log(txnId, amount, "SUCCESS");

        // SEND NOTIFICATION
        notificationSender.sendNotification(recipient,
                "Payment Successful - Amount: Rp " + amount);

        System.out.println("=== PAYMENT FINISHED ===\n");
    }
}