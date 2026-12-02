package com.PracticeSessionOOP;

class Car extends Vehicle {

    Car(int vehicleNumber, String brand, double rentalPricePerDay) {
        super(vehicleNumber, brand, rentalPricePerDay);
    }

    @Override
    double calculateRent(int days) {

        if (days <= 0) {
            System.out.println("Invalid rental days");
            return 0;
        }

        double rent = rentalPricePerDay * days;

        if (days > 15) {
            rent = rent - (rent * 20 / 100);
        }
        else if (days > 7) {
            rent = rent - (rent * 10 / 100);
        }

        return rent;
    }
}
