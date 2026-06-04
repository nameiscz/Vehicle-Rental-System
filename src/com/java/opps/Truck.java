package com.java.opps;

public class Truck extends Vehicle {
    int loadCapacity;


    public Truck(int vehicleId, String brand, int pricePerDay, int loadCapacity) {
        super(vehicleId, brand, pricePerDay);
        this.loadCapacity = loadCapacity;
    }

    @Override
    public int calculateRent(int days) {
        int rent = days * pricePerDay + 500;
        System.out.println("Rent for "+days+" days:"+rent);
        return rent;
    }



}

