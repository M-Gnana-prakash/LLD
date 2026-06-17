package BehavioralDesignPatterns;

interface PaymentStrategy {
    void pay();
}

class UpiPayment implements PaymentStrategy {
    @Override
    public void pay() {
        System.out.println("Pay via UPI");
    }
}

class CardPayment implements PaymentStrategy {
    @Override
    public void pay() {
        System.out.println("Pay via Card");
    }
}

class PaymentService {
    private PaymentStrategy paymentStrategy;
    public PaymentService(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void processPayment() {
        paymentStrategy.pay();
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
}

public class StrategyDesignPattern {
    public static void main(String[] args) {
        PaymentStrategy upi = new UpiPayment();
        PaymentStrategy card = new CardPayment();

        PaymentService service = new PaymentService(upi);
        service.processPayment();

        service.setPaymentStrategy(card);
        service.processPayment();
    }
}
