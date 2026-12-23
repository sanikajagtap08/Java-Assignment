package com.tka.super_this;

import java.util.Scanner;

public class CNG extends Fuel {
	private static Scanner sc = new Scanner(System.in);
	private double price;

	public CNG() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CNG(double price, String type, int quantity, double pricePerLiter) {
		super(type, quantity, pricePerLiter);
		this.price = price;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void acceptCNGData() {
		acceptFuelData();
		System.out.println("Enter price of CNG");
		setPrice(sc.nextDouble());
	}

	@Override
	public String toString() {
		return "CNG [price=" + price + super.toString() + ", " + super.toString() + "]";
	}

}
