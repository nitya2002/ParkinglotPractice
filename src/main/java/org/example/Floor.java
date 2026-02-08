package org.example;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Floor {

    public  List<Parkinglot>twoWheeler = new LinkedList<>();
    public  List<Parkinglot> fourWheeler = new LinkedList<>();
    public Floor(){}

    public void add(Parkinglot lot){
        if(lot.getType() == VehicleType.TwoWheeler){
            twoWheeler.add(lot);
        }else fourWheeler.add(lot);
    }

    public void removeTwoWheeler(int id,VehicleType type){
        List<Parkinglot> lots = (type == VehicleType.TwoWheeler)? twoWheeler: fourWheeler;
        lots.removeIf(lot->lot.getId() == id);
    }
}
