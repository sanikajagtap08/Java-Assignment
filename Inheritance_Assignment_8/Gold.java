package com.tka.inheritance_task_1;

import java.util.Scanner;

public class Gold extends Metal {
	private static Scanner sc = new Scanner(System.in);

	private int karat;
	private double ratePerGram;

	public Gold() {

	}

	public Gold(int karat, double ratePerGram) {
		super();
		setKarat(karat);
		setRatePerGram(ratePerGram);
	}

	public int getKarat() {
		return karat;
	}

	public void setKarat(int karat) {
		this.karat = karat;
	}

	public double getRatePerGram() {
		return ratePerGram;
	}

	public void setRatePerGram(double ratePerGram) {
		this.ratePerGram = ratePerGram;
	}

	public void acceptGoldData() {
		acceptMetalData();
		System.out.println("Enter karat");
		setKarat(sc.nextInt());
		System.out.println("Enter rate per gram");
		setRatePerGram(sc.nextDouble());
	}

	public void displayGoldData() {
		displayMetalData();
		System.out.println("Karat:" + getKarat());
		System.out.println("Rate per gram:" + getRatePerGram());
	}

}
