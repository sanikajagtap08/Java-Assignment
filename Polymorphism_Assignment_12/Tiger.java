package com.tka.polymorphism_2;

import java.util.Scanner;

public class Tiger extends Animal{
   private double runningSpeed;
   private String sound;
   public Tiger() {
	super();
	// TODO Auto-generated constructor stub
   }
  
   public Tiger(String name, String color, int numberOfLegs,double runningSpeed, String sound) {
	super(name, color, numberOfLegs);
	this.runningSpeed = runningSpeed;
	this.sound = sound;
   }

   public double getRunningSpeed() {
	return runningSpeed;
   }

   public void setRunningSpeed(double runningSpeed) {
	this.runningSpeed = runningSpeed;
   }

   public String getSound() {
	return sound;
   }

   public void setSound(String sound) {
	this.sound = sound;
   }
   
   @Override
   public void acceptAnimalData(Scanner sc) {
	   super.acceptAnimalData(sc);
	   System.out.println("Enter running speed of tiger");
	   setRunningSpeed(sc.nextDouble());
	   sc.nextLine();
	   System.out.println("Sound of tiger");
	   setSound(sc.nextLine());
   }
   
   @Override
   public void displayAnimalData() {
	   super.displayAnimalData();
	   System.out.println("Running speed:"+getRunningSpeed());
	   System.out.println("Sound:"+getSound());
   }
}
