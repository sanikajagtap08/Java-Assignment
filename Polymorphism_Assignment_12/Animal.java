package com.tka.polymorphism_2;

import java.util.Scanner;

public class Animal {
	private String name;
	private String color;
	private int numberOfLegs;

	public Animal() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Animal(String name, String color, int numberOfLegs) {
		super();
		this.name = name;
		this.color = color;
		this.numberOfLegs = numberOfLegs;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getNumberOfLegs() {
		return numberOfLegs;
	}

	public void setNumberOfLegs(int numberOfLegs) {
		this.numberOfLegs = numberOfLegs;
	}

	public void acceptAnimalData(Scanner sc) {
		System.out.println("Enter animal name");
		setName(sc.nextLine());
		System.out.println("Enter color");
		setColor(sc.nextLine());
		System.out.println("Enter number of legs");
		setNumberOfLegs(sc.nextInt());
	}

	public void displayAnimalData() {
		System.out.println("Animal Name:" + getName());
		System.out.println("Color:" + getColor());
		System.out.println("Number of legs:" + getNumberOfLegs());
	}
}
