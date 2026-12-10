package com.tka.practice_10;

public class ConstructorBook {
  private String title;
  private String author;
  private double price;
  
  public ConstructorBook(String t, String a) {
	setTitle(t);
	setAuthor(a);
	  setPrice(100);
	displayData();
}
   
   public ConstructorBook(String t, String a, double p) {
		setTitle(t);
		setAuthor(a);
		setPrice(p);
		displayData();
	}
  
  public String getTitle() {
	return title;
  }
  public void setTitle(String t) {
	title = t;
  }
  public String getAuthor() {
	return author;
  }
  public void setAuthor(String a) {
	author = a;
  }
  
  public double getPrice() {
	return price;
}

 public void setPrice(double p) {
	price = p;
 }

 public void displayData() {
	 System.out.println("Title:"+getTitle());
	 System.out.println("Author:"+getAuthor());
	 System.out.println("Price: Rs "+getPrice()+"/-");
	 System.out.println("-----------------");

 }
}
