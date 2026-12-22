package com.tka.inheritance_task_2;

import java.util.Scanner;

public class ElectricalBike extends Bike {
//	private static Scanner sc = new Scanner(System.in);
	private double batteryCapacity;
	private double chargingTime;

	public ElectricalBike() {
		super();
	}

	public ElectricalBike(double batteryCapacity, double chargingTime, String bikeType, int engineCC,String model, String brand, double price) {
		super(bikeType, engineCC,model, brand, price);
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

	public void acceptElectricBikeData(Scanner sc) {
		acceptBikeData(sc);
		System.out.println("Enter battery capacity");
		setBatteryCapacity(sc.nextDouble());
		System.out.println("Enter charging time");
		setChargingTime(sc.nextDouble());
		sc.nextLine();
	}

	public void displayElectricBikeData() {
		displayBikeData();
		System.out.println("Battery Capacity:" + getBatteryCapacity());
		System.out.println("Charging time:" + getChargingTime());
	}
}
