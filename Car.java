package com.tka.constructor_2;

import java.util.Scanner;

public class Car {
	private String model, brand;
	private String color;
	private int manufacturedYear;
	private double price;

	Car() {
		acceptPropertiesOfCar();
		showPropertiesOfCar();
	}

	Car(String m, String b, String c, int mY, double p) {
		setModel(m);
		setBrand(b);
		setColor(c);
		setManufacturedYear(mY);
		setPrice(p);
		showPropertiesOfCar();
	}

	public void setModel(String m) {
		model = m;
	}

	public String getModel() {
		return model;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String b) {
		brand = b;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String c) {
		color = c;
	}

	public int getManufacturedYear() {
		return manufacturedYear;
	}

	public void setManufacturedYear(int manufactured) {
		manufacturedYear = manufactured;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double p) {
		price = p;
	}

	public void acceptPropertiesOfCar() {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter model of car");
		setModel(sc.next());
		System.out.println("Enter brand of car");
		setBrand(sc.next());
		System.out.println("Enter color of car");
		setColor(sc.next());
		System.out.println("Enter manufactured year");
		setManufacturedYear(sc.nextInt());
		System.out.println("Enter price of car");
		setPrice(sc.nextDouble());
	}

	public void showPropertiesOfCar() {
		System.out.println("----------------");
		System.out.println("Model:" + getModel());
		System.out.println("Brand:" + getBrand());
		System.out.println("Color:" + getColor());
		System.out.println("Manufactured year:" + getManufacturedYear());
		System.out.println("Price:" + getPrice());
	}
}
