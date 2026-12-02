package com.PracticeSessionOOP;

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
