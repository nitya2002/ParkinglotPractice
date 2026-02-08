package org.example;

import java.util.List;

public class Parking {
    Ticket ticket;
    Parkinglot lot ;
    Entrace entrace;
    Exit exit;
    public Parking(VehicleType type, List<Floor> floors){
        entrace = new Entrace(type,floors);

    }
    public boolean reservedSpot(){

        lot = entrace.Booklot();
        if(lot == null) return false;
        ticket = entrace.generateTicket(lot);
        System.out.println("Spot with the id "+ lot.getId() +" booked");
        return true;
    }
    public boolean CompleteExit(){
        exit = new Exit(ticket);
        exit.calculateAmount();
        exit.completeExit();
        return true;
    }
}
