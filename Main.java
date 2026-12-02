package com.PracticeSessionOOP;

public class Main {

	public static void main(String[] args) {

		Car c = new Car(101, "Tata", 2000);
		Bike b = new Bike(202, "Honda", 500);

		System.out.println("Car Brand: " + c.brand);
		System.out.println("Car Rent: " + c.calculateRent(3));

		System.out.println("Bike Brand: " + b.brand);
		System.out.println("Bike Rent: " + b.calculateRent(2));
	}
}
