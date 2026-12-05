package org.example.payment;

public class Main {
    public static void main(String[] args) {
        // Credit Card Test
        System.out.println("Credit Card Test");
        CreditCardPayment cc = new CreditCardPayment("TXN-01", 100.0, 500.0);
        System.out.println(cc.pay(200.0));
        System.out.println(cc.getBalance());
        System.out.println(cc.processRefund(50.0));
        System.out.println();

        // E-Wallet Test
        System.out.println("E-Wallet Test");
        EWalletPayment wallet = new EWalletPayment("TXN-02", 100.0, 0.10);
        System.out.println(wallet.pay(50.0));
        System.out.println(wallet.getBalance());
        System.out.println();

        // Interface Type Checking
        System.out.println("Interface Type Checking");
        System.out.println(cc instanceof Refundable);
        System.out.println(wallet instanceof Refundable);
    }
}
