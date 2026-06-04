package com.java.opps;

public abstract class Vehicle {
    protected int vehicleId;
    protected String brand;
    protected int pricePerDay;

    public Vehicle(int vehicleId, String brand, int pricePerDay) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.pricePerDay = pricePerDay;
    }

    public void displayDetails(){
        System.out.println("vehicleId: "+vehicleId);
        System.out.println("brand: "+brand);
        System.out.println("pricePerDay: "+pricePerDay);
    }
    public abstract int calculateRent(int days);

}
