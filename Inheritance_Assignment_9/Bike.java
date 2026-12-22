package com.tka.inheritance_task_2;

import java.util.Scanner;

public class Bike extends Vehicle{
//	private static Scanner sc = new Scanner(System.in);
 
	private String bikeType;
    private int engineCC;
    
	public Bike() {
		super();
	}

	public Bike(String bikeType, int engineCC,String model, String brand, double price) {
		super(model, brand, price);
		this.bikeType = bikeType;
		this.engineCC = engineCC;
	}

	public String getBikeType() {
		return bikeType;
	}
	public void setBikeType(String bikeType) {
		this.bikeType = bikeType;
	}
	public int getEngineCC() {
		return engineCC;
	}
	public void setEngineCC(int engineCC) {
		this.engineCC = engineCC;
	}
    
    public void acceptBikeData(Scanner sc){
    	   acceptVehicleData(sc);
    	   System.out.println("Enter bike type");
    	   setBikeType(sc.nextLine());
    	   System.out.println("Enter bike engine capacity");
    	   setEngineCC(sc.nextInt());
    	   sc.nextLine();
    }
    
    public void displayBikeData() {
    	 displayVehicleData();
    	 System.out.println("Bike Type:"+getBikeType());
    	 System.out.println("Bike Engine Capacity:"+getEngineCC());
    }
}
