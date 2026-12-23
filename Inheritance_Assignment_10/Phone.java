package com.tka.inheritance_task_3;

import java.util.Scanner;

public class Phone {

	private String brand;
	private String color;
	private String phoneNum;
	private double price;

	public Phone() {
		super();
	}

	public Phone(String brand, String color, String phoneNum, double price) {
		super();
		setBrand(brand);
		setColor(color);
		setPhoneNum(phoneNum);
		setPrice(price);
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getPhoneNum() {
		return phoneNum;
	}

	public void setPhoneNum(String phoneNum) {
		this.phoneNum = phoneNum;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void acceptPhoneData(Scanner sc) {
		System.out.println("Enter brand");
		setBrand(sc.nextLine());
		System.out.println("Enter color");
		setColor(sc.nextLine());
		System.out.println("Enter phone number");
		setPhoneNum(sc.nextLine());
		
		System.out.println("Enter price");
		setPrice(sc.nextDouble());
		sc.nextLine();
	}

	public void displayPhoneData() {
		System.out.println("Brand:" + getBrand());
		System.out.println("Color:" + getColor());
		System.out.println("Phone number:" + getPhoneNum());
		System.out.println("Price:" + getPrice());
	}

}
