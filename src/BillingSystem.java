

public class BillingSystem implements OrderObserver {

    @Override
    public void update(Order order) {
        System.out.println("Billing system updated: Payment processing started.");
    }
}

