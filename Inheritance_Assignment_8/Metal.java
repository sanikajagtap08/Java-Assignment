package com.tka.inheritance_task_1;

import java.util.Scanner;

public class Metal {
	private static Scanner sc = new Scanner(System.in);
	private String name;
	private String color;
	private double weight;

	public Metal() {
		super();

	}

	public Metal(String name, String color, double weight) {
		super();
		setName(name);
		setColor(color);
		setWeight(weight);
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

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public void acceptMetalData() {
		System.out.println("Enter name of metal");
		setName(sc.nextLine());
		System.out.println("Enter color of metal");
		setColor(sc.nextLine());
		System.out.println("Enter weight of metal");
		setWeight(sc.nextDouble());
	}

	public void displayMetalData() {
		System.out.println("Metal Name:" + getName());
		System.out.println("Metal color:" + getColor());
		System.out.println("Weight:" + getWeight());
	}

}
