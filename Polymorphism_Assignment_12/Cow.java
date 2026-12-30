package com.tka.polymorphism_2;

import java.util.Scanner;

public class Cow extends Animal {
	private double milkProductionPerDay;

	public Cow() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Cow(String name, String color, int numberOfLegs, double milkProductionPerDay) {
		super(name, color, numberOfLegs);
		this.milkProductionPerDay = milkProductionPerDay;
	}

	public double getMilkProductionPerDay() {
		return milkProductionPerDay;
	}

	public void setMilkProductionPerDay(double milkProductionPerDay) {
		this.milkProductionPerDay = milkProductionPerDay;
	}

	@Override
	public void acceptAnimalData(Scanner sc) {
		super.acceptAnimalData(sc);
		System.out.println("Enter milk production of cow per day");
		setMilkProductionPerDay(sc.nextDouble());
	}

	@Override
	public void displayAnimalData() {
		super.displayAnimalData();
		System.out.println("Milk production:" + getMilkProductionPerDay());
	}
}
