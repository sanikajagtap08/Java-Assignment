package com.tka.array_task;

import java.util.Scanner;

public class Netflix {
private int userId;
private String userName;
private String movieName;
private double subscription;
     
      private static Scanner sc = new Scanner(System.in);
      private static Netflix n[]= new Netflix[10];
      private static int index=0;
      
  public Netflix() {
	  
  }
  
  public Netflix(int id, String name, String mName, double subs) {
	  setUserId(id);
	  setUserName(name);
	  setMovieName(mName);
	  setSubscription(subs);
	  displayData();
  }

  public int getUserId() {
	return userId;
  }

  public void setUserId(int userId) {
	this.userId = userId;
  }

  public String getUserName() {
	return userName;
  }

  public void setUserName(String userName) {
	this.userName = userName;
  }

  public String getMovieName() {
	return movieName;
  }

  public void setMovieName(String movieName) {
	this.movieName = movieName;
  }

  public double getSubscription() {
	return subscription;
  }

  public void setSubscription(double subscription) {
	this.subscription = subscription;
  }
  
  public static void enteredNetflixData() {
	  System.out.println("Enter data in array");
	  for(int i=0;i<n.length;i++) {
		  n[i]=new Netflix();
		  n[i].acceptProperties();
	  }
  }
  
  public static void showNetflixData() {
	  for(int i=0;i<n.length;i++) {
		  if(n[i]!=null) {
		  n[i].displayData();
		  System.out.println("-------------");
		  }
	  }
  }
  
  public static void sortBySubcriptionDes() {
	  for(int i=0;i<n.length;i++) {
		  for(int j=i+1;j<n.length;j++) {
			  if(n[i] != null && n[j] != null && n[i].getSubscription() < n[j].getSubscription()) {
				  Netflix netflix=n[i];
				  n[i]=n[j];
				  n[j]=netflix;
			  }
		  }
	  }
  }
  
  public static void addNetflix(Netflix netflix) {
	  for (int i = 0; i < n.length; i++) {
		  if (n[i] == null) {
			  n[i] = netflix;
			  index++;
			  return;
		  }
	  }
	  System.out.println("Customer list is full(max 10 customers)");
	  
  }
  
  public static void searchCustomer() {
	  System.out.println("Enter user id to search");
	  int id= sc.nextInt();
	  
	  for(int i=0;i<n.length;i++) {
		  if(n[i]!=null && n[i].getUserId()==id) {
			  n[i].displayData();
		  }
	  }
  }
  
public static void updateCustomer() {
	  System.out.println("Enter user id to update");
	  int id= sc.nextInt();
	  
	  for(int i=0;i<n.length;i++) {
		  if(n[i]!=null && n[i].getUserId()==id) {
			  n[i].acceptProperties();
			  System.out.println("Updated successfully");
			  
		  }
	  }

  }

public static void deleteCustomer() {
	System.out.println("Enter user id to delete");
	  int id= sc.nextInt();
	  
	  for(int i=0;i<n.length;i++) {
		  if(n[i]!=null && n[i].getUserId()==id) {
			  n[i]=null;
			  System.out.println("Deleted successfully");
			  
		  }
	  }
}
  
  public static void showMenu() {
	  int choice;
	  do {
		  System.out.println("1.Add Customer");
		  System.out.println("2.Search Customer");
		  System.out.println("3.Update Customer");
		  System.out.println("4.Delete Customer");
		  System.out.println("5.Show all customer");
		  System.out.println("6.Exit");
		  System.out.println("Enter your choice");
		  choice =sc.nextInt();
		  
		  switch(choice) {
		  case 1:
			 Netflix netflix = new Netflix();
			 netflix.acceptProperties();
			 addNetflix(netflix);
			 break;
			 
		  case 2:
			  searchCustomer();
			  break;
			  
		  case 3:
			  updateCustomer();
			  break;
			  
		  case 4:
			  deleteCustomer();
			  break;
			  
		  case 5:
			  showNetflixData();
			  break;
			  
		  case 6:
			  System.out.println("Exit");
			  break;
			  
		  default:
			  System.out.println("Invalid choice");
			  break;
		  }
	  }while(choice!=6);
  }
  
  public void acceptProperties() {
	  System.out.println("Enter User Id");
	  setUserId(sc.nextInt());
	  sc.nextLine();
	  System.out.println("Enter User Name");
	  setUserName(sc.nextLine());

	  System.out.println("Enter Movie name");
	  setMovieName(sc.nextLine());
	 
	  double sub;
	  do {
		  System.out.println("Enter subscrption (149 / 199 / 499 / 649)");
		  sub = sc.nextDouble();
		  if (sub == 149 || sub == 199 || sub == 499 || sub == 649) {
			  setSubscription(sub);
		  } else {
			  System.out.println("Invalid subscription! Only 149, 199, 499, or 649 allowed.");
		  }
	  } while (sub != 149 && sub != 199 && sub != 499 && sub != 649);
  }
  
  public void displayData() {
	  System.out.println("User Id:"+getUserId());
	  System.out.println("User name:"+getUserName());
	  System.out.println("Movie name:"+getMovieName());
	  System.out.println("Subscription:"+getSubscription());
  }
}
