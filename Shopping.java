package com.PracticeSessionOOP;

import java.util.Scanner;

//Online Shopping – Method Overloading
//
//Create a class Shopping with overloaded methods:
//calculatePrice(int price)
//
//calculatePrice(int price, int quantity)
//
//calculatePrice(int price, int quantity, int discount)
//
//
//Apply these conditions:
//- If total price is above ₹5000, give a 10% discount.
//- If total price is above ₹10000, give a 20% discount.
//- Use switch to display payment options:
//  1. UPI
//  2. Credit Card
//  3. Cash on Delivery

public class Shopping {
	
	    void calculatePrice(int price)
	    {
	        double total = price;
	        double discount = 0;

	        if (total > 10000)
	        {
	            discount = 20;
	        }
	        else if (total > 5000)
	        {
	            discount = 10;
	        }

	        double finalPrice = total - (total * discount / 100);

	        System.out.println("Total Price = " + total);
	        System.out.println("Discount = " + discount + "%");
	        System.out.println("Final Price = " + finalPrice);
	    }

	    void calculatePrice(int price, int quantity)
	    {
	        double total = price * quantity;
	        double discount = 0;

	        if (total > 10000)
	        {
	            discount = 20;
	        }
	        else if (total > 5000)
	        {
	            discount = 10;
	        }

	        double finalPrice = total - (total * discount / 100);

	        System.out.println("Total Price = " + total);
	        System.out.println("Discount = " + discount + "%");
	        System.out.println("Final Price = " + finalPrice);
	    }

	    void calculatePrice(int price, int quantity, int discount)
	    {
	        double total = price * quantity;

	        if (total > 10000)
	        {
	            discount = 20;
	        }
	        else if (total > 5000)
	        {
	            discount = 10;
	        }

	        double finalPrice = total - (total * discount / 100);

	        System.out.println("Total Price = " + total);
	        System.out.println("Discount = " + discount + "%");
	        System.out.println("Final Price = " + finalPrice);
	    }

	    public static void main(String[] args)
	    {
	        Shopping s = new Shopping();

	        s.calculatePrice(4000);
	        s.calculatePrice(3000, 2);
	        s.calculatePrice(2500, 5, 5);

	        Scanner sc = new Scanner(System.in);

	        System.out.println("Select Payment Option:");
	        System.out.println("1. UPI");
	        System.out.println("2. Credit Card");
	        System.out.println("3. Cash on Delivery");

	        int choice = sc.nextInt();

	        switch (choice)
	        {
	            case 1:
	                System.out.println("Payment through UPI");
	                break;

	            case 2:
	                System.out.println("Payment through Credit Card");
	                break;

	            case 3:
	                System.out.println("Cash on Delivery selected");
	                break;

	            default:
	                System.out.println("Invalid Payment Option");
	        }

	        sc.close();
	    }
	}


