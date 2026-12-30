package com.tka.polimorphism;

import java.util.Scanner;

public class OfficeTable extends Table{
	private boolean hasKeyboardTray;


 public OfficeTable() {
		super();
		// TODO Auto-generated constructor stub
	}


	 public OfficeTable(String material, String color, double price, String shape,boolean hasKeyboardTray) {
			super(material, color, price, shape);
			this.hasKeyboardTray = hasKeyboardTray;
		}
 
	 
	 public boolean isHasKeyboardTray() {
		return hasKeyboardTray;
	}


	 public void setHasKeyboardTray(boolean hasKeyboardTray) {
		 this.hasKeyboardTray = hasKeyboardTray;
	 }

	 @Override
	 public void acceptTableData(Scanner sc) {
		    super.acceptTableData(sc);
		   System.out.println("Table has keyboard trap?");
		   setHasKeyboardTray(sc.nextBoolean());
	 }
	 
	 @Override
	 public void displayTableData() {
		 super.displayTableData();
		   System.out.println("Has keyboard trap :"+isHasKeyboardTray());
	 }
}
