package com.PracticeSessionOOP;

public class ATMMain {

	public static void main(String[] args) {

		ATM atm = new ATM();

		int enteredPin = 1234;
		int attempts = 0;

		while (attempts < 3) {

			if (atm.checkPin(enteredPin)) {
				break;
			} else {
				attempts++;
			}
		}

		if (attempts == 3) {
			System.out.println("Account Blocked");
		} else {

			int choice = 1;

			do {

				switch (choice) {

				case 1:
					atm.checkBalance();
					break;

				case 2:
					atm.withdrawMoney(2000);
					break;

				case 3:
					atm.depositMoney(500);
					break;

				case 4:
					System.out.println("Thank You");
					break;

				default:
					System.out.println("Invalid Choice");
				}

				choice++;

			} while (choice <= 4);
		}
	}
}
