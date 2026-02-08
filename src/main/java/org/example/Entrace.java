package org.example;

import java.util.List;

public class Entrace {
    ParkingLotManager parkingLotManager;
    VehicleType type;

    public Entrace(VehicleType type, List<Floor> floors){
        this.type = type;
        ParkingLotManagerFactory pmf = new ParkingLotManagerFactory(floors);
        parkingLotManager = pmf.getParkingLotManager(type);
    }

    public Parkinglot Booklot(){
        return parkingLotManager.BookLot();
    }

    public Ticket generateTicket(Parkinglot lot){
        return new Ticket(type,lot);
    }
}
