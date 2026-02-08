package org.example;

import java.util.List;

public class ParkingLotManagerFactory {
    private final List<Floor> floors;
    public ParkingLotManagerFactory(List<Floor> floors){
        this.floors = floors;
    }
    public ParkingLotManager getParkingLotManager(VehicleType type){
        if(type == VehicleType.TwoWheeler) return new TwoWheelerManager(floors);
        else return new FourWheelerManager(floors);
    }
}
