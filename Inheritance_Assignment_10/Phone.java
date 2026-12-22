package com.tka.has_a_relation_task1;

import java.util.Scanner;

public class Phone {
//	private static Scanner sc = new Scanner(System.in);

	private String Brand;
	private String color;
	private long phoneNum;
	private double price;

	public Phone() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Phone(String brand, String color, long phoneNum, double price) {
		super();
		Brand = brand;
		setColor(color);
		setPhoneNum(phoneNum);
		setPrice(price);
	}

	public String getBrand() {
		return Brand;
	}

	public void setBrand(String brand) {
		Brand = brand;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public long getPhoneNum() {
		return phoneNum;
	}

	public void setPhoneNum(long phoneNum) {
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
		setPhoneNum(sc.nextLong());
		sc.nextLine();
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
