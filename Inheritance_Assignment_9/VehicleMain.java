package com.tka.inheritance_task_2;

import java.util.Scanner;

public class VehicleMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ElectricalCar car = new ElectricalCar();
		car.acceptElectricCarData(sc);
		car.displayElectricCarData();

		ElectricalBike bike = new ElectricalBike();
		bike.acceptElectricBikeData(sc);
		bike.displayElectricBikeData();

		ElectricalAutoRickshaw auto = new ElectricalAutoRickshaw();
		auto.acceptElectricAutoData(sc);
		auto.displayElectricAutoData();

		Truck t = new Truck();
		t.acceptTruckData(sc);
		t.displayTruckData();

	}
}
