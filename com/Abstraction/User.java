package com.Abstraction;

abstract class ATM {
	abstract void withdraw(int amount);
}

class SBI extends ATM {
	int bal;

	public SBI(int bal) {

		this.bal = bal;
	}

	@Override
	public void withdraw(int amount) {
		if (amount < bal) {
			bal -= amount;
			System.out.println(amount + " Withdraw Completed");
			System.out.println(bal + " Is avilable Balance");
		} else {
			System.out.println("Insufficient Balance");
		}

	}

}

class ICICI extends ATM {
	int bal;

	public ICICI(int bal) {

		this.bal = bal;
	}

	@Override
	public void withdraw(int amount) {
		if (amount < bal) {
			bal -= amount;
			System.out.println(amount + " Withdraw Completed");
			System.out.println(bal + " Is avilable Balance");
		} else {
			System.out.println("Insufficient Balance");
		}

	}

}

class AXIS extends ATM {
	int bal;

	public AXIS(int bal) {

		this.bal = bal;
	}

	@Override
	public void withdraw(int amount) {
		if (amount < bal) {
			bal -= amount;
			System.out.println(amount + " Withdraw Completed");
			System.out.println(bal + " Is avilable Balance");
		} else {
			System.out.println("Insufficient Balance");
		}

	}

}

public class User {
	public static void main(String[] args) {
		ATM a;
		a = new SBI(2000);
		a.withdraw(2000);
		System.out.println("===========");
		a = new ICICI(2000);
		a.withdraw(1000);
		System.out.println("============");
		a = new AXIS(2000);
		a.withdraw(500);
	}

}
