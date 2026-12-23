package com.tka.super_this;

import java.util.Scanner;

public class Car extends Vehicle {
//	private static Scanner sc = new Scanner(System.in);

	private int seatingCapacity;
	private boolean hasSunRoof;

	public Car(int seatingCapacity, boolean hasSunRoof, String model, String brand, double price, Fuel fuel,
			Tyre tyre) {
		super(fuel, tyre, model, brand, price);
		this.seatingCapacity = seatingCapacity;
		this.hasSunRoof = hasSunRoof;
	}

	public Car() {
		super();

	}

	public int getSeatingCapacity() {
		return seatingCapacity;
	}

	public void setSeatingCapacity(int seatingCapacity) {
		this.seatingCapacity = seatingCapacity;
	}

	public boolean getHasSunRoof() {
		return hasSunRoof;
	}

	public void setHasSunRoof(boolean hasSunRoof) {
		this.hasSunRoof = hasSunRoof;
	}

	public void acceptCarData(Scanner sc) {
		acceptVehicleData(sc);
		System.out.println("Enter seating capacity");
		setSeatingCapacity(sc.nextInt());
		System.out.println("Enter has sun roof");
		setHasSunRoof(sc.nextBoolean());
		sc.nextLine();
	}

	@Override
	public String toString() {
		return "Car [seatingCapacity=" + seatingCapacity + ", hasSunRoof=" + hasSunRoof + ", " + super.toString() + "]";
	}

}
