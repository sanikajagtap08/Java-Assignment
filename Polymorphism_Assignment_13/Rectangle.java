package com.tka.polymorphism_3;

import java.util.Scanner;

public class Rectangle extends GeoShape {
	private double length;
	private double width;

	public Rectangle() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Rectangle(String shapeName, double area, double perimeter, double length, double width) {
		super(shapeName, area, perimeter);
		this.length = length;
		this.width = width;
	}

	public double getLength() {
		return length;
	}

	public void setLength(double length) {
		this.length = length;
	}

	public double getWidth() {
		return width;
	}

	public void setWidth(double width) {
		this.width = width;
	}

	@Override
	public void acceptGeoData(Scanner sc) {
		super.acceptGeoData(sc);
		System.out.println("Enter length of rectangle");
		setLength(sc.nextDouble());
		System.out.println("Enter width of rectangle");
		setWidth(sc.nextDouble());
		sc.nextLine();

		setArea(getLength() * getWidth());
	   setPerimeter(2 * (getLength() + getWidth()));
	}

	@Override
	public void displayGeoData() {
		super.displayGeoData();
		System.out.println("Length:" + getLength());
		System.out.println("Width:" + getWidth());

	}

}
