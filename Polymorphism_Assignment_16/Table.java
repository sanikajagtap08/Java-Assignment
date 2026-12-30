package com.tka.polimorphism;

import java.util.Scanner;

public class Table {
 private String material;
 private String color;
 private double price;
 private String shape;
 public Table() {
	super();
	// TODO Auto-generated constructor stub
 }
 public Table(String material, String color,double price ,String shape) {
	super();
	this.material = material;
	this.color = color;
	this.price=price;
	this.shape = shape;
 }
 public String getMaterial() {
	return material;
 }
 public void setMaterial(String material) {
	this.material = material;
 }
 public String getColor() {
	return color;
 }
 public void setColor(String color) {
	this.color = color;
 }
 public String getShape() {
	return shape;
 }
 public void setShape(String shape) {
	this.shape = shape;
 }
 
 public double getPrice() {
	return price;
}
 public void setPrice(double price) {
	this.price = price;
 }
 public void acceptTableData(Scanner sc) {
	 System.out.println("Enter material of table");
	 setMaterial(sc.nextLine());
	 sc.nextLine();
	 System.out.println("Enter color");
	 setColor(sc.nextLine());
	 System.out.println("Enter price");
	 setPrice(sc.nextDouble());
	 sc.nextLine();
	 System.out.println("Enter shape of table");
	 setShape(sc.nextLine());
 }
 
 public void displayTableData() {
	 System.out.println("Material:"+getMaterial());
	 System.out.println("Color:"+getColor());
	 System.out.println("Price:"+getPrice());
	 System.out.println("Shape:"+getShape());
 }
}
