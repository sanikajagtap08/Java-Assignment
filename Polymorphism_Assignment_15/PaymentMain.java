package com.tka.polymorphism_5;

import java.util.Scanner;

public class PaymentMain {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("----Debit Card ----");
	DebitCardPayment debit = new DebitCardPayment();
	debit.acceptPaymentData(sc);
	debit.displayPaymentData();
	
	System.out.println("----Net Banking----");
	NetBankingPayment net = new NetBankingPayment();
	net.acceptPaymentData(sc);
	net.displayPaymentData();
}
}
