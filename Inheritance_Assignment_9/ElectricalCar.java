package com.tka.inheritance_task_2;

import java.util.Scanner;

public class ElectricalCar extends Car{
//	private static Scanner sc = new Scanner(System.in);

	private double batteryCapacity;
	private double chargingTime;
	
	
	public ElectricalCar() {
		super();
	}

	public ElectricalCar(int seatingCapacity, boolean hasSunRoof, String model, String brand, double price,
			double batteryCapacity, double chargingTime) {
		super(seatingCapacity, hasSunRoof, model, brand, price);
		this.batteryCapacity = batteryCapacity;
		this.chargingTime = chargingTime;
	}
	
	public double getBatteryCapacity() {
		return batteryCapacity;
	}
	public void setBatteryCapacity(double batteryCapacity) {
		this.batteryCapacity = batteryCapacity;
	}
	public double getChargingTime() {
		return chargingTime;
	}
	public void setChargingTime(double chargingTime) {
		this.chargingTime = chargingTime;
	}
	
	public void acceptElectricCarData(Scanner sc) {
		acceptCarData(sc);
		System.out.println("Enter battery capacity");
		setBatteryCapacity(sc.nextDouble());
		System.out.println("Enter charging time");
		setChargingTime(sc.nextDouble());
		sc.nextLine();
	}
	
	public void displayElectricCarData() {
		displayCarData();
		System.out.println("Battery Capacity:"+getBatteryCapacity());
		System.out.println("Charging time:"+getChargingTime());
	}
	
}
