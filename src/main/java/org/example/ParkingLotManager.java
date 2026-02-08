package org.example;

import java.util.LinkedList;
import java.util.List;

public abstract class ParkingLotManager {
    protected final List<Floor> floors;

    public ParkingLotManager(List<Floor> floors){
        this.floors = floors;
    }

    public abstract Parkinglot BookLot();


}
