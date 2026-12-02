package com.PracticeSessionOOP;
//Vehicle Rental System – Inheritance
//Create a parent class Vehicle:
//- Vehicle number
//- Brand
//- Rental price per day
//Create two child classes:
//- Car
//- Bike
//Override a method calculateRent(int days).
//
//Conditions:
//- If rental days are more than 7, give a 10% discount.
//- If rental days are more than 15, give a 20% discount.
//- If rental days are less than or equal to zero, display an invalid rental message.

class Vehicle {

       int vehicleNumber;
    String brand;
    double rentalPricePerDay;

    Vehicle(int vehicleNumber, String brand, double rentalPricePerDay) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.rentalPricePerDay = rentalPricePerDay;
    }

    double calculateRent(int days) {
        return rentalPricePerDay * days;
    }
}



