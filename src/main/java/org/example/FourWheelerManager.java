package org.example;

import java.util.List;

public class FourWheelerManager extends ParkingLotManager{

    public FourWheelerManager(List<Floor>floors){
        super(floors);
    }
    @Override
    public Parkinglot BookLot(){
        for(var floor : floors) {
            for(var lot : floor.fourWheeler){
                if(lot.getStatus() == Status.Available) {
                    lot.setStatus(Status.Reserved);
                }
            }
        }
        return null;
    }
}
