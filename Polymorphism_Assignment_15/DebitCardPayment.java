package com.tka.polymorphism_5;

import java.util.Scanner;

public class DebitCardPayment extends Payment{
 private String cardHolderName;
 private int pin;
 public DebitCardPayment() {
	super();
	// TODO Auto-generated constructor stub
 }
 
 public DebitCardPayment(int paymentId, double amount, String paymentDate,String cardHolderName, int pin) {
	super(paymentId, amount, paymentDate);
	this.cardHolderName = cardHolderName;
	this.pin = pin;
 }

 public String getCardHolderName() {
	return cardHolderName;
 }

 public void setCardHolderName(String cardHolderName) {
	this.cardHolderName = cardHolderName;
 }

 public int getPin() {
	return pin;
 }

 public void setPin(int pin) {
	this.pin = pin;
 }
  
 @Override
 public void acceptPaymentData(Scanner sc) {
	 super.acceptPaymentData(sc);
	 System.out.println("Enter Card Holder Name");
	 setCardHolderName(sc.nextLine());
	 System.out.println("Enter PIN");
	 setPin(sc.nextInt());
 }
 @Override

 public void displayPaymentData() {
	 super.displayPaymentData();
	 System.out.println("Card HOlder Name:"+getCardHolderName());
	 System.out.println("PIN:"+getPin());
 }
}
