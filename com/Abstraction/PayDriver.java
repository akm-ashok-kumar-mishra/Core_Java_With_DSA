package com.Abstraction;

import java.util.Scanner;

@FunctionalInterface
interface Payble {
	void pay();
}

class Upi implements Payble {
	@Override
	public void pay() {
		System.out.println("Paid By Using UPI");
	}
}

class CreditCard implements Payble {
	@Override
	public void pay() {
		System.out.println("Paid By Using Credit Card");
	}
}

class DebitCard implements Payble {
	@Override
	public void pay() {
		System.out.println("Paid By Using Debit Card");
	}
}

public class PayDriver {

	public static Payble get() {
		Scanner scn = new Scanner(System.in);
		System.out.println("1.UPI\n2.Credit card\n3.Debit Card\n4.None");
		int n = scn.nextInt();
		if (n == 1)
			return new Upi();
		else if (n == 2)
			return new CreditCard();
		else if (n == 3)
			return new DebitCard();
		else
			System.out.println("Invalid");
		return null;

	}

	public static void main(String[] args) {
		Payble p = get();
		p.pay();

	}

}
