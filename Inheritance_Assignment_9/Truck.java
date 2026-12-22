package com.tka.inheritance_task_2;

import java.util.Scanner;

public class Truck extends Vehicle{
//	private static Scanner sc = new Scanner(System.in);

	 private double loadCapacity;
	 private int numberOfWheels;
	 
	 
	 public Truck() {
		super();
	}
	 
	 public Truck(double loadCapacity, int numberOfWheels,String model, String brand, double price) {
		super(model,brand,price);
		this.loadCapacity = loadCapacity;
		this.numberOfWheels = numberOfWheels;
	}
	 public double getLoadCapacity() {
		 return loadCapacity;
	 }
	 public void setLoadCapacity(double loadCapacity) {
		 this.loadCapacity = loadCapacity;
	 }
	 public int getNumberOfWheels() {
		 return numberOfWheels;
	 }
	 public void setNumberOfWheels(int numberOfWheels) {
		 this.numberOfWheels = numberOfWheels;
	 }
	 
	 public void acceptTruckData(Scanner sc) {
		 acceptVehicleData(sc);
		 System.out.println("Enter load capacity of truck");
		 setLoadCapacity(sc.nextDouble());
		 System.out.println("Enter number of wheels");
		 setNumberOfWheels(sc.nextInt());
		 sc.nextLine();
	 }
	 
	 public void displayTruckData() {
		 displayVehicleData();
		 System.out.println("Loading capacity of Truck:"+getLoadCapacity());
		 System.out.println("Number of wheels:"+getNumberOfWheels());
	 }
}
