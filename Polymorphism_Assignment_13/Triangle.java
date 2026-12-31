package com.tka.polymorphism_3;

import java.util.Scanner;

public class Triangle extends GeoShape {
	private double base;
	private double height;

	public Triangle() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Triangle(String shapeName, double area, double perimeter, double base, double height) {
		super(shapeName, area, perimeter);
		this.base = base;
		this.height = height;
	}

	public double getBase() {
		return base;
	}

	public void setBase(double base) {
		this.base = base;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	@Override
	public void acceptGeoData(Scanner sc) {
		super.acceptGeoData(sc);
		System.out.println("Enter base of triangle");
		setBase(sc.nextDouble());
		System.out.println("Enter height of triangle");
		setHeight(sc.nextDouble());
		sc.nextLine();

		setArea(0.5*getBase()*getHeight());
		setPerimeter(3 * getBase());
	}

	@Override
	public void displayGeoData() {
		super.displayGeoData();
		System.out.println("Base:" + getBase());
		System.out.println("Height:" + getHeight());
	}

}
