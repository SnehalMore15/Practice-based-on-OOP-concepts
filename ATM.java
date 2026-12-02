package com.PracticeSessionOOP;

//ATM Simulation – Encapsulation
//
//Create an ATM class with private variables:
//- PIN
//- Balance
//Implement:
//- checkPin()
//- checkBalance()
//- withdrawMoney()
//- depositMoney()
//Requirements:
//- Allow maximum 3 incorrect PIN attempts.
//- Use a loop to display the ATM menu.
//- Use switch for menu selection.
//- Stop the program when the user selects Exit.
//- Do not allow withdrawal if the balance is insufficient.

public class ATM {

	private int pin = 1234;
	private double balance = 10000;

	public boolean checkPin(int enteredPin) {

		if (enteredPin == pin) {
			System.out.println("Correct PIN");
			return true;
		} else {
			System.out.println("Incorrect PIN");
			return false;
		}
	}

	public void checkBalance() {
		System.out.println("Balance: " + balance);
	}

	public void withdrawMoney(double amount) {

		if (amount > balance) {
			System.out.println("Insufficient Balance");
		} else {
			balance = balance - amount;
			System.out.println("Withdrawal Successful");
			System.out.println("Balance: " + balance);
		}
	}

	public void depositMoney(double amount) {

		balance = balance + amount;
		System.out.println("Deposit Successful");
		System.out.println("Balance: " + balance);
	}
}
