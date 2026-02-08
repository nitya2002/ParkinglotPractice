package org.example;

import java.util.LinkedList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Parkinglot lot1 = new Parkinglot(1,40,VehicleType.TwoWheeler);
        Parkinglot lot2 = new Parkinglot(2,20,VehicleType.FouWheeler);

        Floor floor = new Floor();
        floor.add(lot1);
        floor.add(lot2);
        List<Floor> floors = new LinkedList<>();
        floors.add(floor);
        Parking parking = new Parking(VehicleType.TwoWheeler,floors);

        boolean isok = parking.reservedSpot();
        if(!isok) {
            System.out.println("All spots are filled");
        }else{
            parking.CompleteExit();
        }



    }
}