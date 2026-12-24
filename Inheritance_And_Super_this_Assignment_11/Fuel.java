package com.tka.super_this;

import java.util.Scanner;

public class Fuel {
//	private static Scanner sc = new Scanner(System.in);
	private String type;
	private int quantity;;
	private double pricePerLiter;

	public Fuel() {
		super();

	}

	public Fuel(String type, int quantity, double pricePerLiter) {
		super();
		this.type = type;
		this.quantity = quantity;
		this.pricePerLiter = pricePerLiter;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPricePerLiter() {
		return pricePerLiter;
	}

	public void setPricePerLiter(double pricePerLiter) {
		this.pricePerLiter = pricePerLiter;
	}

	public void acceptFuelData(Scanner sc) {
		System.out.println("Enter type of fuel");
		setType(sc.nextLine());
		System.out.println("Enter quantity of fuel (in litres)");
		setQuantity(sc.nextInt());
		System.out.println("Enter price per litre");
		setPricePerLiter(sc.nextDouble());
		sc.nextLine();
	}

	@Override
	public String toString() {
		return "Fuel [type=" + type + ", quantity=" + quantity + ", pricePerLiter=" + pricePerLiter + "]";
	}
}
