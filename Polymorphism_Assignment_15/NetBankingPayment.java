package com.tka.polymorphism_5;

import java.util.Scanner;

public class NetBankingPayment extends Payment {
	private String userId;
	private String accountNumber;

	public NetBankingPayment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public NetBankingPayment(int paymentId, double amount, String paymentDate, String userId, String accountNumber) {
		super(paymentId, amount, paymentDate);
		this.userId = userId;
		this.accountNumber = accountNumber;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	@Override
	public void acceptPaymentData(Scanner sc) {
		super.acceptPaymentData(sc);
		System.out.println("Enter User Id");
		setUserId(sc.nextLine());
		System.out.println("Enter Account number");
		setAccountNumber(sc.nextLine());
	}
	
	@Override
	public void displayPaymentData() {
		super.displayPaymentData();
		System.out.println("User ID:"+getUserId());
		System.out.println("Account number:"+getAccountNumber());
	}
}
