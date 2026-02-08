package org.example;

public class Parkinglot {
    private int id;
    private int amount;
    private Status status;
    private VehicleType type;
    public Parkinglot(int id,int amount,VehicleType type){
        this.id = id;
        this.amount = amount;
        this.type = type;
        this.status = Status.Available;
    }
    public VehicleType getType(){
        return type;
    }
    public int getId() {
        return id;
    }

    public Status getStatus(){
        return status;
    }

    public int getAmount(){
        return amount;
    }

    public void setStatus(Status status){
        this.status = status;
    }
}
