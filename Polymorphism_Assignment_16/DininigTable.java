package com.tka.polimorphism;

import java.util.Scanner;

public class DininigTable extends Table{
   private int seatingCapacity;

   public DininigTable() {
	super();
	// TODO Auto-generated constructor stub
   }


   public DininigTable(String material, String color, double price, String shape,int seatingCapacity) {
	super(material, color, price, shape);
	this.seatingCapacity = seatingCapacity;
   }


   public int getSeatingCapacity() {
	return seatingCapacity;
   }


   public void setSeatingCapacity(int seatingCapacity) {
	this.seatingCapacity = seatingCapacity;
   }
   
   @Override
   public void acceptTableData(Scanner sc) {
	    super.acceptTableData(sc);
	   System.out.println("Enter seating capacity");
	   setSeatingCapacity(sc.nextInt());
   }
   
   @Override
   public void displayTableData() {
	   super.displayTableData();
	   System.out.println("Seating capacity:"+getSeatingCapacity());
   }
}
