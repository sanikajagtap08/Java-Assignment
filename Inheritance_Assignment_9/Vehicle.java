package com.tka.inheritance_task_2;

import java.util.Scanner;

public class Vehicle {
//	private static Scanner sc = new Scanner(System.in);

	private String model;
	private String brand;
	private double price;

	public Vehicle() {
		super();

	}

	public Vehicle(String model, String brand, double price) {
		super();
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

	public void acceptVehicleData(Scanner sc) {
		System.out.println("Enter model name of vehicle");
		setModel(sc.nextLine());
		System.out.println("Enter brand name");
		setBrand(sc.nextLine());
		System.out.println("Enter price");
		setPrice(sc.nextDouble());
		sc.nextLine();
	}

	public void displayVehicleData() {
		System.out.println("Model:" + getModel());
		System.out.println("Brand:" + getBrand());
		System.out.println("Price:" + getPrice());
	}
}
