package com.tka.super_this;

import java.util.Scanner;

public class VehicleMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Fuel fuel = new Fuel();
		Tyre tyre = new Tyre();

		// Truck
		Truck truck = new Truck();
		truck.setFuel(fuel);
		truck.setTyre(tyre);
		truck.acceptTruckData(sc);
		System.out.println(truck);
		System.out.println();

		// Car
		Car car = new Car();
		car.setFuel(fuel);
		car.setTyre(tyre);
		car.acceptCarData(sc);
		System.out.println(car);
		System.out.println();

		// Bike
		Bike bike = new Bike();
		bike.setFuel(fuel);
		bike.setTyre(tyre);
		bike.acceptBikeData(sc);
		System.out.println(bike);
		System.out.println();

		// AutoRickshaw
		AutoRickshaw auto = new AutoRickshaw();
		auto.setFuel(fuel);
		auto.setTyre(tyre);
		auto.acceptAutoData(sc);
		System.out.println(auto);

	}
}
