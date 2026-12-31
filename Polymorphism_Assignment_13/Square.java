package com.tka.polymorphism_3;

import java.util.Scanner;

public class Square extends GeoShape {
	private double side;

	public Square() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Square(String shapeName, double area, double perimeter, double side) {
		super(shapeName, area, perimeter);
		this.side = side;
	}

	public double getSide() {
		return side;
	}

	public void setSide(double side) {
		this.side = side;
	}

	@Override
	public void acceptGeoData(Scanner sc) {
		super.acceptGeoData(sc);
		System.out.println("Enter side of square");
		setSide(sc.nextDouble());
		sc.nextLine();

		setArea(getSide()*getSide());
		setPerimeter(4 * getSide());
	}

	@Override
	public void displayGeoData() {
		super.displayGeoData();
		System.out.println("Side:" + getSide());
	}

}
