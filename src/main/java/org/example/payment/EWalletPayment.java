package org.example.payment;

class EWalletPayment extends PaymentMethod {
    private double cashbackRate;

    public EWalletPayment(String transactionId, double balance, double cashbackRate) {
        super(transactionId, balance);
        this.cashbackRate = cashbackRate;
    }
    @Override
    public boolean pay(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            balance += amount * cashbackRate;
            return true;
        }
        return false;
    }
}
