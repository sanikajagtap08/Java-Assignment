package com.tka.has_a_relation_task1;

import java.util.Scanner;

public class SmartPhone extends Phone{
	private int storage;
	private int ram;

	public SmartPhone() {
		super();
	}

	public SmartPhone(int storage, int ram) {
		super();
		setStorage(storage);
		setRam(ram);
	}

	public int getStorage() {
		return storage;
	}

	public void setStorage(int storage) {
		this.storage = storage;
	}

	public int getRam() {
		return ram;
	}

	public void setRam(int ram) {
		this.ram = ram;
	}

	public void acceptSmartPhoneData(Scanner sc) {
		acceptPhoneData(sc);
		System.out.println("Enter storage");
		setStorage(sc.nextInt());
		System.out.println("Enter ram");
		setRam(sc.nextInt());
	}

	public void displaySmartPhoneData() {
		displayPhoneData();
		System.out.println("Storage:" + getStorage());
		System.out.println("Ram:" + getRam());
	}
}
