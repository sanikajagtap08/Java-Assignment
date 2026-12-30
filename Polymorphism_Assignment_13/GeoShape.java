package com.tka.polymorphism_3;

import java.util.Scanner;

public class GeoShape {
	private String shapeName;
	private double area;
	private double perimeter;

	public GeoShape() {
		super();
		// TODO Auto-generated constructor stub
	}

	public GeoShape(String shapeName, double area, double perimeter) {
		super();
		this.shapeName = shapeName;
		this.area = area;
		this.perimeter = perimeter;
	}

	public String getShapeName() {
		return shapeName;
	}

	public void setShapeName(String shapeName) {
		this.shapeName = shapeName;
	}

	public double getArea() {
		return area;
	}

	public void setArea(double area) {
		this.area = area;
	}

	public double getPerimeter() {
		return perimeter;
	}

	public void setPerimeter(double perimeter) {
		this.perimeter = perimeter;
	}

	public void acceptGeoData(Scanner sc) {
		System.out.println("Enter Shape name");
		setShapeName(sc.next());
		
		System.out.println("Enter area");
		setArea(sc.nextDouble());
		sc.nextLine();
		System.out.println("Enter perimeter");
		setPerimeter(sc.nextDouble());
		sc.nextLine();
	}

	public void displayGeoData() {
		System.out.println("Shape Name:" + getShapeName());
		System.out.println("Area:" + getArea());
		System.out.println("Perimeter:" + getPerimeter());
	}
}
