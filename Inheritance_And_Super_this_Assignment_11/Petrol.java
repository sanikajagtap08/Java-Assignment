package com.tka.super_this;

import java.util.Scanner;

public class Petrol extends Fuel {
	private static Scanner sc = new Scanner(System.in);

	private double density;

	public double getDensity() {
		return density;
	}

	public void setDensity(double density) {
		this.density = density;
	}

	public Petrol() {
		super();
	}

	public Petrol(double density) {
		super();
		this.density = density;
	}

	public void acceptPetrolData() {
		acceptFuelData();
		System.out.println("Enter density");
		setDensity(sc.nextDouble());
	}

	@Override
	public String toString() {
		return "Petrol [density=" + density + ", " + super.toString() + "]";
	}

}
