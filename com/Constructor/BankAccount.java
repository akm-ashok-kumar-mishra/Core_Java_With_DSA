package com.Constructor;

public class BankAccount {
	String accountHolderName;
	long accountNum;
	double balance;

	public BankAccount(String accountHolderName, long accountNum, double balance) {

		this.accountHolderName = accountHolderName;
		this.accountNum = accountNum;
		this.balance = balance;
		System.out.println("Bank Account Created");
	}

	public void deposit(double amount) {
		balance += amount;
		System.out.println("Deposited " + amount);
		System.out.println("Balance = " + balance);

	}

	public void withdraw(double amount) {
		if (amount <= balance) {
			balance -= amount;
			System.out.println(amount + " Withdraw Successful ");
			System.out.println("Balance = " + balance);

		} else
			System.out.println("Insufficient Balance");

	}

	public void display() {
		System.out.println("AccountHolderName : " + accountHolderName);
		System.out.println("AccountNum : " + accountNum);
		System.out.println("Balance : " + balance);
	}

	public static void main(String[] args) {
		BankAccount b1 = new BankAccount("Ashok Kumar Mishra", 123456789, 1000.00);
		b1.display();
		b1.deposit(3000);
		b1.withdraw(4000);
		b1.withdraw(3000);
		b1.deposit(2000);
		b1.withdraw(2000);

	}

}
