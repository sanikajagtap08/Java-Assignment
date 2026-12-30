package com.tka.polymorphism_5;

import java.util.Scanner;

public class Payment {
	private int paymentId;
	private double amount;
	private String paymentDate;

	public Payment() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Payment(int paymentId, double amount, String paymentDate) {
		super();
		this.paymentId = paymentId;
		this.amount = amount;
		this.paymentDate = paymentDate;
	}

	public int getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getPaymentDate() {
		return paymentDate;
	}

	public void setPaymentDate(String paymentDate) {
		this.paymentDate = paymentDate;
	}

	public void acceptPaymentData(Scanner sc) {
		System.out.println("Enter payment Id");
		setPaymentId(sc.nextInt());
		System.out.println("Enter payment amount");
		setAmount(sc.nextDouble());
		sc.nextLine();
		System.out.println("Enter payment Date");
		setPaymentDate(sc.nextLine());
		
	}

	public void displayPaymentData() {
		System.out.println("Payment Id:" + getPaymentId());
		System.out.println("Payment Amount:" + getAmount());
		System.out.println("Payment Date:" + getPaymentDate());
	}
}
