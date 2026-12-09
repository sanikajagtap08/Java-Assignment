package com.tka.practice_10;

import java.util.Scanner;

public class Account {
	private long accountNumber;
	private double balance;

	public Account() {
		acceptData();
		validation();
//	displayData();
	}

	public Account(long accNum, double b) {
		setAccountNumber(accNum);
		setBalance(b);
		validation();
//	displayData();
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(long accNum) {
		accountNumber = accNum;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double b) {
		balance = b;
	}

	public void validation() {

		if (getAccountNumber() <= 0 || getBalance() <= 0) {
			System.out.println("Enter valid data. Balance cannot be negative ");
		} else {
			displayData();
		}
	}

	public void acceptData() {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter account number");
		setAccountNumber(sc.nextLong());
		System.out.println("Enter balance");
		setBalance(sc.nextDouble());
	}

	public void displayData() {
		System.out.println("Account number:" + getAccountNumber());
		System.out.println("Balance:" + getBalance());
	}
}
