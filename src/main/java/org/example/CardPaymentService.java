package org.example;

public class CardPaymentService implements IPaymentService{

    @Override
    public boolean pay(double amount) {
        System.out.println("Amount paid through card "+ amount);
        return true;
    }
}
