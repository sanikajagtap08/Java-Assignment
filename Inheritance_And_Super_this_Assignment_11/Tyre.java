package com.tka.super_this;

import java.util.Scanner;

public class Tyre {
//	private static Scanner sc = new Scanner(System.in);
	private int numberOfTyres;
	private double price;

	public Tyre() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Tyre(int numberOfTyres, double price) {
		super();
		this.numberOfTyres = numberOfTyres;
		this.price = price;
	}

	public int getNumberOfTyres() {
		return numberOfTyres;
	}

	public void setNumberOfTyres(int numberOfTyres) {
		this.numberOfTyres = numberOfTyres;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void acceptTyreData(Scanner sc) {
		System.out.println("Enter number of tyres");
		setNumberOfTyres(sc.nextInt());
		System.out.println("Enter price");
		setPrice(sc.nextDouble());
		sc.nextLine();
	}

	@Override
	public String toString() {
		return "Tyre [numberOfTyres=" + numberOfTyres + ", price=" + price + "]";
	}

}
