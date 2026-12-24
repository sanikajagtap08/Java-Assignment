package com.tka.super_this;

import java.util.Scanner;

public class Diesel extends Fuel {
//	private static Scanner sc = new Scanner(System.in);

	private double density;

	public double getDensity() {
		return density;
	}

	public void setDensity(double density) {
		this.density = density;
	}

	public Diesel() {
		super();

	}

	public Diesel(String type, int quantity, double pricePerLiter, double density) {
		super(type, quantity, pricePerLiter);
		this.density = density;
	}

	public void acceptDieselData(Scanner sc) {
		acceptFuelData(sc);
		System.out.println("Enter density of diesel");
		setDensity(sc.nextDouble());
	}

	@Override
	public String toString() {
		return "Diesel [density=" + density + ", " + super.toString() + "]";
	}
}
