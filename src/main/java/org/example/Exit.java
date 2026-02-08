package org.example;

public class Exit {
    Ticket ticket;
    ICalculatePaymentStrategy calculatePaymentStrategy;
    IPaymentService paymentService;
    double amounttopay;
    public Exit(Ticket ticket){
        calculatePaymentStrategy  = new CalculatePerHour();
        paymentService = new CardPaymentService();
        this.ticket = ticket;
    }

    public void calculateAmount()
    {
        amounttopay = calculatePaymentStrategy.calculate(40,4);
    }

    public void completeExit(){
        paymentService.pay(amounttopay);
        ticket.lot.setStatus(Status.Available);
        System.out.println("ParkingSpot with Id "+ticket.lot.getId()+" is available");
    }
}
