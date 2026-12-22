package com.tka.inheritance_task_2;

import java.util.Scanner;

public class AutoRickshaw extends Vehicle{
//	private static Scanner sc = new Scanner(System.in);

	private int passengerCapacity;
	private boolean hasMeter;;
	
	public AutoRickshaw() {
		super();
		
	}
	
	public AutoRickshaw(int passengerCapacity, boolean hasMeter,String model, String brand, double price) {
		super(model, brand, price);
		this.passengerCapacity = passengerCapacity;
		this.hasMeter = hasMeter;
	}



	public int getPassengerCapacity() {
		return passengerCapacity;
	}
	public void setPassengerCapacity(int passengerCapacity) {
		this.passengerCapacity = passengerCapacity;
	}
	
	public boolean isHasMeter() {
		return hasMeter;
	}

	public void setHasMeter(boolean hasMeter) {
		this.hasMeter = hasMeter;
	}
	
	
	public void acceptAutoData(Scanner sc) {
		acceptVehicleData(sc);
		System.out.println("Enter passenger capacity of auto");
		setPassengerCapacity(sc.nextInt());
		System.out.println("Has meter?");
		setHasMeter(sc.nextBoolean());
		sc.nextLine();
	}
	
	public void displayAutoData() {
		displayVehicleData();
		System.out.println("Passenger capacity:"+getPassengerCapacity());
		System.out.println("Has Meter:"+isHasMeter());
	}
}
