package com.tka.inheritance_task_2;

import java.util.Scanner;

public class Car extends Vehicle{
//	private static Scanner sc = new Scanner(System.in);

	private int seatingCapacity;
	private boolean hasSunRoof;
	
	
	public Car(int seatingCapacity, boolean hasSunRoof,String model, String brand, double price) {
		super(model, brand, price);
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
		
	}

	public void displayCarData() {
		displayVehicleData();
		System.out.println("Seating capacity:" + getSeatingCapacity());
		System.out.println("Has sun roof:" + getHasSunRoof());
	}
}
