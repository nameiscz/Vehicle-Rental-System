package com.java.opps;

public class Car extends Vehicle {
    int numberOfSeats;

    public Car(int vehicleId, String brand, int pricePerDay, int numberOfSeats) {
        super(vehicleId, brand, pricePerDay);
        this.numberOfSeats = numberOfSeats;
    }

    @Override
    public int calculateRent(int days) {
        int rent = days*pricePerDay;
        System.out.println("Rent for "+days+" days:"+rent);
        return rent;
    }
}






