package ua.edu.ucu.apps.orders.payment;

public class PayPalPaymentStrategy implements Payment {
    private final boolean validAccount;
    private double charged;

    public PayPalPaymentStrategy(String email) {
        validAccount = email != null && email.matches("[^\\s@]+@[^\\s@.]+(?:\\.[^\\s@.]+)+");
    }

    @Override
    public boolean pay(double amount) {
        if (!validAccount || !Double.isFinite(amount) || amount <= 0) {
            return false;
        }
        charged += amount;
        return true;
    }

    public double getCharged() {
        return charged;
    }
}
