package com.tka.super_this;

import java.util.Scanner;

public class Truck extends Vehicle {
//	private static Scanner sc = new Scanner(System.in);

	private double loadCapacity;
	private int numberOfWheels;

	public Truck() {
		super();
	}

	public Truck(double loadCapacity, int numberOfWheels, String model, String brand, double price, Fuel fuel,
			Tyre tyre) {
		super(fuel, tyre, model, brand, price);
		this.loadCapacity = loadCapacity;
		this.numberOfWheels = numberOfWheels;
	}

	public double getLoadCapacity() {
		return loadCapacity;
	}

	public void setLoadCapacity(double loadCapacity) {
		this.loadCapacity = loadCapacity;
	}

	public int getNumberOfWheels() {
		return numberOfWheels;
	}

	public void setNumberOfWheels(int numberOfWheels) {
		this.numberOfWheels = numberOfWheels;
	}

	public void acceptTruckData(Scanner sc) {
		acceptVehicleData(sc);
		System.out.println("Enter load capacity of truck");
		setLoadCapacity(sc.nextDouble());
		System.out.println("Enter number of wheels");
		setNumberOfWheels(sc.nextInt());
		sc.nextLine();
	}

	@Override
	public String toString() {
		return "Truck [loadCapacity=" + loadCapacity + ", numberOfWheels=" + numberOfWheels + ", " + super.toString()
				+ "]";
	}

}
