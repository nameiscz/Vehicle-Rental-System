package com.java.opps;

public class Main {
    public static void main(String[] args){

        System.out.println("---------------------------------------");

        Vehicle car = new Car(1,"Tata",200,5);
        car.displayDetails();
        car.calculateRent(10);

        System.out.println("---------------------------------------");

        Vehicle bike = new Bike(2,"Yamaha",150,6);
        bike.displayDetails();
        bike.calculateRent(5);

        System.out.println("---------------------------------------");

        Vehicle truck = new Truck(3,"Toyota",250,100);
        truck.displayDetails();
        truck.calculateRent(6);



    }
}
