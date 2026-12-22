package com.tka.inheritance_task_2;

import java.util.Scanner;

public class ElectricalAutoRickshaw extends AutoRickshaw {
//	private static Scanner sc = new Scanner(System.in);
	private double batteryCapacity;
	private double chargingTime;

	public ElectricalAutoRickshaw() {
		super();
	}

	public ElectricalAutoRickshaw(double batteryCapacity, double chargingTime, int passengerCapacity,
			boolean hasMeter, String model, String brand, double price) {
		super(passengerCapacity, hasMeter, model, brand, price);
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

	public void acceptElectricAutoData(Scanner sc) {
		acceptAutoData(sc);
		System.out.println("Enter battery capacity");
		setBatteryCapacity(sc.nextDouble());
		System.out.println("Enter charging time");
		setChargingTime(sc.nextDouble());
		sc.nextLine();
	}

	public void displayElectricAutoData() {
		displayAutoData();
		System.out.println("Battery Capacity:" + getBatteryCapacity());
		System.out.println("Charging time:" + getChargingTime());
	}
}
