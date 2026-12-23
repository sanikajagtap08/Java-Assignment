package com.tka.inheritance_task_3;

import java.util.Scanner;

public class LandLinePhone extends Phone {
	private String dialType;
	private String connectionType;

	public LandLinePhone() {
		super();
	}

	public LandLinePhone(String dialType, String connectionType,String brand, String color, String phoneNumber, double price) {
		super(brand, color, phoneNumber, price);
		setDialType(dialType);
		setConnectionType(connectionType);
	}

	public String getDialType() {
		return dialType;
	}

	public void setDialType(String dialType) {
		this.dialType = dialType;
	}

	public String getConnectionType() {
		return connectionType;
	}

	public void setConnectionType(String connectionType) {
		this.connectionType = connectionType;
	}

	public void acceptLandLinePhoneData(Scanner sc) {
		acceptPhoneData(sc);
		System.out.println("Enter dial type");
		setDialType(sc.nextLine());
		System.out.println("Enter connection type");
		setConnectionType(sc.nextLine());

	}

	public void displayLandLinePhoneData() {
		displayPhoneData();
		System.out.println("Dial Type:" + getDialType());
		System.out.println("Connection type:" + getConnectionType());

	}
}
