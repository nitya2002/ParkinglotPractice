package org.example;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class Ticket {
    public LocalDateTime entryTime;
    VehicleType type;
    Parkinglot lot;

    public Ticket(VehicleType type, Parkinglot lot){
        this.type =type;
        this.lot = lot;
        entryTime = LocalDateTime.now();
    }
}
