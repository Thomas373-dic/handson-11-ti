package latihan5_dip;

// GOOD
import latihan5_dip.good.CardValidator;
import latihan5_dip.good.FraudDetector;
import latihan5_dip.good.PaymentGateway;
import latihan5_dip.good.TransactionLogger;
import latihan5_dip.good.NotificationSender;
import latihan5_dip.good.LuhnCardValidator;
import latihan5_dip.good.RuleBasedFraudDetector;
import latihan5_dip.good.StripePaymentGateway;
import latihan5_dip.good.DatabaseTransactionLogger;
import latihan5_dip.good.EmailNotificationSender;
import latihan5_dip.good.PaymentService;
import latihan5_dip.good.PayPalPaymentGateway;

public class DIPPractice {
    public static void main(String[] args) {

        /*
         * LATIHAN 5: DEPENDENCY INVERSION PRINCIPLE (DIP)
         */

        // ===== PART 1: BAD PRACTICE - Melanggar DIP =====
        System.out.println("=== BAD PRACTICE: Melanggar DIP ===\n");

        latihan5_dip.bad.PaymentService badService = new latihan5_dip.bad.PaymentService();
        badService.processPayment("4532-1234-5678-9010", 150000.0, "user@example.com");

        System.out.println("\n--- Analisis Masalah ---");
        System.out.println("PaymentService TIGHTLY COUPLED dengan concrete classes:");
        System.out.println("1. new CardValidator()");
        System.out.println("2. new FraudDetector()");
        System.out.println("3. new PaymentGateway()");
        System.out.println("4. new TransactionLogger()");
        System.out.println("5. new NotificationSender()");
        System.out.println("\nMasalah:");
        System.out.println("✗ Hard to test");
        System.out.println("✗ Hard to extend");
        System.out.println("✗ Hard to reuse");
        System.out.println("✗ Tight coupling");
        System.out.println("✗ Tidak bisa swap gateway tanpa ubah code");

        System.out.println("\n" + "=".repeat(70));



        // ===== PART 2: GOOD PRACTICE - Mengikuti DIP =====
        System.out.println("\n=== GOOD PRACTICE: Mengikuti DIP ===\n");

        // --- Setup 1: Stripe Payment Gateway ---
        System.out.println("--- Setup 1: Stripe Payment Gateway ---");

        CardValidator cardValidator = new LuhnCardValidator();
        FraudDetector fraudDetector = new RuleBasedFraudDetector();
        PaymentGateway stripeGateway = new StripePaymentGateway();
        TransactionLogger transactionLogger = new DatabaseTransactionLogger();
        NotificationSender notificationSender = new EmailNotificationSender();

        PaymentService stripePaymentService = new PaymentService(
                cardValidator,
                fraudDetector,
                stripeGateway,
                transactionLogger,
                notificationSender
        );

        stripePaymentService.processPayment("4532-1234-5678-9010", 150000.0, "user@example.com");


        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n--- Setup 2: PayPal Payment Gateway ---");

        PaymentGateway paypalGateway = new PayPalPaymentGateway();

        PaymentService paypalPaymentService = new PaymentService(
                cardValidator,
                fraudDetector,
                paypalGateway,
                transactionLogger,
                notificationSender
        );

        paypalPaymentService.processPayment("4532-9876-5432-1098", 250000.0, "buyer@example.com");


        System.out.println("\n" + "=".repeat(70));
        System.out.println("\n--- Setup 3: Testing with Mock (Unit Testing Simulation) ---");

        System.out.println("✓ Dengan DIP, kita bisa inject MOCK object untuk unit testing!");
        System.out.println("✓ Tidak perlu ubah PaymentService sama sekali.");

        System.out.println("\n--- Keuntungan Setelah Refactoring ---");
        System.out.println("✓ Loose coupling");
        System.out.println("✓ Easy to test");
        System.out.println("✓ Flexible (ganti gateway kapan saja)");
        System.out.println("✓ Reusable");
        System.out.println("✓ Follow DIP");
        System.out.println("✓ Open for extension");
    }
}
