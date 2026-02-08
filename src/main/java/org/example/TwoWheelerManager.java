package org.example;

import java.util.List;

public class TwoWheelerManager extends ParkingLotManager{
    public TwoWheelerManager(List<Floor> floors){
        super(floors);
    }
    @Override
    public Parkinglot BookLot(){

        for(var floor : floors) {
            for(var lot : floor.twoWheeler){
                if(lot.getStatus() == Status.Available) {
                    lot.setStatus(Status.Reserved);
                    return lot;
                }
            }
        }
        return null;
    }

}
