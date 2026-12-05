package org.example.payment;

// Abstract Class
abstract class PaymentMethod {
    protected String transactionId;
    protected double balance;

    public PaymentMethod(String transactionId, double balance) {
        this.transactionId = transactionId;
        this.balance = balance;
    }

//    Getter
    public String getTransactionId() {
        return transactionId;
    }

    public double getBalance() {
        return balance;
    }

//    Abstract Method
    public abstract boolean pay(double amount);
}
