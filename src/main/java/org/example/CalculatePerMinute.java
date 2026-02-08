package org.example;

public class CalculatePerMinute implements ICalculatePaymentStrategy{

    @Override
    public double calculate(int amount,int timeInHour){
        int min = timeInHour*60;
        return min*amount;
    }
}
