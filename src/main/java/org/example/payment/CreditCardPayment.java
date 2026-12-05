package org.example.payment;

import javax.naming.NameAlreadyBoundException;

public class CreditCardPayment extends PaymentMethod implements Refundable {
    private double creditLimit;

    public CreditCardPayment(String transactionId, double balance, double creditLimit) {
        super(transactionId, balance);
        this.creditLimit = creditLimit;
    }

    public double getCreditLimit() {
        return creditLimit;
    }

    @Override
    public boolean pay(double amount) {
        if (amount > 0 && amount <= (balance + creditLimit)) {
            if (amount <= balance) {
                balance -= amount;
            } else {
                double shortage = amount - balance;
                balance = 0.0;
                creditLimit -= shortage;
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean processRefund(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }
}
