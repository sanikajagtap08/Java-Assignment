package com.tka.polimorphism;

import java.util.Scanner;

public class StudyTable extends Table{
	private  int numberOfDrawers;
 

 public StudyTable() {
		super();
		// TODO Auto-generated constructor stub
	}

 
	public StudyTable(String material, String color, double price, String shape,int numberOfDrawers) {
		super(material, color, price, shape);
		this.numberOfDrawers = numberOfDrawers;
	}


	public int getNumberOfDrawers() {
		return numberOfDrawers;
	}


	public void setNumberOfDrawers(int numberOfDrawers) {
		this.numberOfDrawers = numberOfDrawers;
	}

	public void acceptStudyData(Scanner sc) {
		super.acceptTableData(sc);
	   System.out.println("Enter number of drawers");
	   setNumberOfDrawers(sc.nextInt());
   }
   
   public void displayStudyData() {
	   super.displayTableData();
	   System.out.println("Number of drawers :"+getNumberOfDrawers());
   }
}
