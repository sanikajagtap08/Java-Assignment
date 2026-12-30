package com.tka.polymorphism_3;

import java.util.Scanner;

public class GeoShapeMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Circle circle = new Circle();
		circle.acceptGeoData(sc);
		circle.displayGeoData();

		Square square = new Square();
		square.acceptGeoData(sc);
		square.displayGeoData();

		Rectangle rect = new Rectangle();
		rect.acceptGeoData(sc);
		rect.displayGeoData();

		Triangle triangle = new Triangle();
		triangle.acceptGeoData(sc);
		triangle.displayGeoData();
	}
}
