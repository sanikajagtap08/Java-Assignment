package com.tka.super_this;

import java.util.Scanner;

public class Vehicle {
//	private static Scanner sc = new Scanner(System.in);
	private Fuel fuel;
	private Tyre tyre;

	private String model;
	private String brand;
	private double price;

	public Vehicle() {
		super();
		this.fuel = new Fuel();
		this.tyre = new Tyre();
	}

	public Vehicle(Fuel fuel, Tyre tyre, String model, String brand, double price) {
		super();
		this.fuel = fuel;
		this.tyre = tyre;
		this.model = model;
		this.brand = brand;
		this.price = price;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public Fuel getFuel() {
		return fuel;
	}

	public void setFuel(Fuel fuel) {
		this.fuel = fuel;
	}

	public Tyre getTyre() {
		return tyre;
	}

	public void setTyre(Tyre tyre) {
		this.tyre = tyre;
	}

	public void acceptVehicleData(Scanner sc) {
		System.out.println("Enter model name of vehicle");
		setModel(sc.nextLine());
		System.out.println("Enter brand name");
		setBrand(sc.nextLine());
		System.out.println("Enter price");
		setPrice(sc.nextDouble());
		sc.nextLine();

		fuel.acceptFuelData(sc);
		tyre.acceptTyreData(sc);
	}

	public void displayVehicleData() {
		System.out.println("Model:" + getModel());
		System.out.println("Brand:" + getBrand());
		System.out.println("Price:" + getPrice());

	}

	@Override
	public String toString() {
		return "Vehicle [fuel=" + fuel + ", tyre=" + tyre + ", model=" + model + ", brand=" + brand + ", price=" + price
				+ "]";
	}

}
