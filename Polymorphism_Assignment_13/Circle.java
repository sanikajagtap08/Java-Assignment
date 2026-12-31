package com.tka.polymorphism_3;

import java.util.Scanner;

public class Circle extends GeoShape {
	private double radius;
	private double diameter;

	public Circle() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Circle(String shapeName, double area, double perimeter, double radius, double diameter) {
		super(shapeName, area, perimeter);
		this.radius = radius;
		this.diameter = diameter;
	}

	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}

	public double getDiameter() {
		return diameter;
	}

	public void setDiameter(double diameter) {
		this.diameter = diameter;
	}

	public void acceptGeoData(Scanner sc) {
		super.acceptGeoData(sc);
		System.out.println("Enter radius of circle");
		setRadius(sc.nextDouble());
		sc.nextLine();

		setDiameter(getRadius()*2);
		setArea(Math.PI*getRadius()*getRadius());
		setPerimeter(2*Math.PI*getRadius());
	}

	public void displayGeoData() {
		super.displayGeoData();
		System.out.println("Radius:" + getRadius());
		System.out.println("Diameter:" + getDiameter());
	}
}
