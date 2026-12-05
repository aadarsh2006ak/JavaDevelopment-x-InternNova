/**
 * Week 5 - Task 2: Interface — Payment System (20 Marks)
 *
 * Objective: Create a 'Payment' interface with pay() and showPaymentDetails()
 * methods, implement it differently in UPIPayment and CardPayment classes,
 * and demonstrate polymorphic behavior.
 *
 * Explanation of Interfaces:
 * 1. An interface in Java is a completely abstract contract that defines method signatures
 *    without implementation (abstract methods by default).
 * 2. Classes use the 'implements' keyword to provide concrete behavior for all interface methods.
 * 3. Interfaces achieve 100% abstraction and allow Java to support multiple inheritance of type.
 * 4. Different classes can implement the same interface in distinct ways, enabling loose coupling.
 */
public class Task2 {

    // Payment Interface
    interface Payment {
        void pay(double amount);
        void showPaymentDetails();
    }

    // Implementation 1: UPI Payment
    static class UPIPayment implements Payment {
        private String upiId;
        private String payerName;
        private double lastPaidAmount;
        private String transactionStatus;

        public UPIPayment(String upiId, String payerName) {
            this.upiId = upiId;
            this.payerName = payerName;
            this.transactionStatus = "Pending";
        }

        @Override
        public void pay(double amount) {
            if (amount <= 0) {
                this.transactionStatus = "Failed (Invalid Amount)";
                System.out.println("[UPI] Payment failed: Amount must be greater than zero.");
                return;
            }
            this.lastPaidAmount = amount;
            this.transactionStatus = "Success (Instant UPI Settlement)";
            System.out.printf("[UPI] Processing Rs. %.2f via UPI ID '%s'...%n", amount, upiId);
            System.out.println("[UPI] Payment successful! Verified via 6-digit UPI PIN.");
        }

        @Override
        public void showPaymentDetails() {
            System.out.println("--------------------------------------------------");
            System.out.println("Payment Mode   : Unified Payments Interface (UPI)");
            System.out.println("Payer Name     : " + payerName);
            System.out.println("UPI ID         : " + upiId);
            System.out.printf("Amount Paid    : Rs. %.2f%n", lastPaidAmount);
            System.out.println("Status         : " + transactionStatus);
        }
    }

    // Implementation 2: Card Payment
    static class CardPayment implements Payment {
        private String cardHolderName;
        private String maskedCardNumber;
        private String cardNetwork;
        private double lastPaidAmount;
        private String transactionStatus;

        public CardPayment(String cardHolderName, String cardNumber, String cardNetwork) {
            this.cardHolderName = cardHolderName;
            this.maskedCardNumber = "XXXX-XXXX-XXXX-" + cardNumber.substring(Math.max(0, cardNumber.length() - 4));
            this.cardNetwork = cardNetwork;
            this.transactionStatus = "Pending";
        }

        @Override
        public void pay(double amount) {
            if (amount <= 0) {
                this.transactionStatus = "Failed (Invalid Amount)";
                System.out.println("[CARD] Payment failed: Amount must be greater than zero.");
                return;
            }
            this.lastPaidAmount = amount;
            this.transactionStatus = "Success (3D-Secure OTP Verified)";
            System.out.printf("[CARD] Authorizing Rs. %.2f on %s Card (%s)...%n", amount, cardNetwork, maskedCardNumber);
            System.out.println("[CARD] Payment authorized and settled!");
        }

        @Override
        public void showPaymentDetails() {
            System.out.println("--------------------------------------------------");
            System.out.println("Payment Mode   : Debit / Credit Card (" + cardNetwork + ")");
            System.out.println("Card Holder    : " + cardHolderName);
            System.out.println("Card Number    : " + maskedCardNumber);
            System.out.printf("Amount Paid    : Rs. %.2f%n", lastPaidAmount);
            System.out.println("Status         : " + transactionStatus);
        }
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("        TASK 2: INTERFACE - PAYMENT SYSTEM        ");
        System.out.println("==================================================");

        // Using Payment interface references for both implementations
        Payment upi = new UPIPayment("aadarsh@okaxis", "Aadarsh");
        Payment card = new CardPayment("Aadarsh", "4532891023456789", "VISA");

        System.out.println("1. Executing UPI Payment:");
        upi.pay(2500.00);
        upi.showPaymentDetails();

        System.out.println("\n2. Executing Card Payment:");
        card.pay(7499.50);
        card.showPaymentDetails();

        System.out.println("==================================================");
    }
}
