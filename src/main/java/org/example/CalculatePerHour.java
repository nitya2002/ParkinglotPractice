package org.example;

public class CalculatePerHour implements ICalculatePaymentStrategy{

    @Override
    public double calculate(int amount,int timeInHour){
        return amount*timeInHour;
    }
}
