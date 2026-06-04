package com.java.opps;

public class Bike extends Vehicle {

    int hasGear;

    public Bike(int vehicleId, String brand, int pricePerDay, int hasGear) {
        super(vehicleId, brand, pricePerDay);
        this.hasGear = hasGear;
    }

    @Override
    public int calculateRent(int days) {
        int rent = (int) (days * pricePerDay * 0.9);
        System.out.println("Rent for "+days+" days:"+rent);
        return rent;
    }
}
