class Payment {
    private double amount;
    private String transactionId;

    public void setDetails(double amt, String id) {
        amount = amt; transactionId = id;
    }

    public void processPayment() {
        System.out.println("Processing payment...");
    }
}

class CreditCardPayment extends Payment {
    private String cardNumber;

    public void setCard(String card) { cardNumber = card; }

    @Override
    public void processPayment() {
        System.out.println("Paid using Credit Card");
    }
}

class UPIPayment extends Payment {
    private String upiId;

    public void setUpi(String upi) { upiId = upi; }

    @Override
    public void processPayment() {
        System.out.println("Paid using UPI");
    }
}
public class Payment1 {
    public static void main(String[] args) {

        Payment p;

        
        p = new CreditCardPayment();
        p.setDetails(5000, "TXN123");
        ((CreditCardPayment) p).setCard("1234-5678-9012");
        p.processPayment();

        
        p = new UPIPayment();
        p.setDetails(2000, "TXN456");
        ((UPIPayment) p).setUpi("user@upi");
        p.processPayment();
    }
}
