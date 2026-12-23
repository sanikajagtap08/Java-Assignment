package com.tka.super_this;

import java.util.Scanner;

public class Bike extends Vehicle {
//	private static Scanner sc = new Scanner(System.in);

	private String bikeType;
	private int engineCC;

	public Bike() {
		super();
	}

	public Bike(String bikeType, int engineCC, String model, String brand, double price, Fuel fuel, Tyre tyre) {
		super(fuel, tyre, model, brand, price);
		this.bikeType = bikeType;
		this.engineCC = engineCC;
	}

	public String getBikeType() {
		return bikeType;
	}

	public void setBikeType(String bikeType) {
		this.bikeType = bikeType;
	}

	public int getEngineCC() {
		return engineCC;
	}

	public void setEngineCC(int engineCC) {
		this.engineCC = engineCC;
	}

	public void acceptBikeData(Scanner sc) {
		acceptVehicleData(sc);
		System.out.println("Enter bike type");
		setBikeType(sc.nextLine());
		System.out.println("Enter bike engine capacity");
		setEngineCC(sc.nextInt());
		sc.nextLine();
	}

	@Override
	public String toString() {
		return "Bike [bikeType=" + bikeType + ", engineCC=" + engineCC + ", " + super.toString() + "]";
	}
}
