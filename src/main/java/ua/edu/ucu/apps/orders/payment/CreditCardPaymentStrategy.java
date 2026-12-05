package ua.edu.ucu.apps.orders.payment;

public class CreditCardPaymentStrategy implements Payment {
    private final boolean validAccount;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        String digits = cardNumber == null ? "" : cardNumber.replace(" ", "");
        validAccount = passesLuhn(digits);
    }

    private static boolean passesLuhn(String digits) {
        if (!digits.matches("[0-9]{16}")) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < digits.length(); i++) {
            int digit = digits.charAt(i) - '0';
            if (i % 2 == 0) {
                digit *= 2;
                if (digit > 9) {
                    digit -= 9;
                }
            }
            sum += digit;
        }
        return sum % 10 == 0;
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
