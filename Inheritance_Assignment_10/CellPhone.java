package com.tka.inheritance_task_3;

import java.util.Scanner;

public class CellPhone extends Phone{
  private String simType;
  private String networkType;
  public CellPhone() {
	super();
  }
  public CellPhone(String simType, String networkType,String brand, String color, String phoneNumber, double price) {
	super(brand, color, phoneNumber, price);
	setSimType(simType);
	setNetworkType(networkType);
  }
  public String getSimType() {
	return simType;
  }
  public void setSimType(String simType) {
	this.simType = simType;
  }
  public String getNetworkType() {
	return networkType;
  }
  public void setNetworkType(String networkType) {
	this.networkType = networkType;
  }
  
  public void acceptCellPhoneData(Scanner sc) {
	  acceptPhoneData(sc);
		System.out.println("Enter sim type");
		setSimType(sc.nextLine());
		System.out.println("Enter network type");
		setNetworkType(sc.nextLine());
		
	}

	public void displayCellPhoneData() {
		displayPhoneData();
		System.out.println("Sim Type:" + getSimType());
		System.out.println("Network type:" + getNetworkType());
		
	}
}
