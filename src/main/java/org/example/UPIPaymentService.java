package org.example;

public class UPIPaymentService implements IPaymentService {

    @Override
    public boolean pay(double amount){
        System.out.println("AmountPaid "+ amount);
        return true;
    }
}
