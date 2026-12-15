package com.tka.array_task;

public class NetflixMain {
	public static void main(String[] args) {
		Netflix netflix = new Netflix();
		Netflix netflix1= new Netflix(101,"Ram","ABCD",149);
		Netflix.addNetflix(netflix1);
         System.out.println("-------------");

//		Netflix.enteredNetflixData();
//		Netflix.showNetflixData();
//		
		
		Netflix.showMenu();
		System.out.println("Sorted array by subscription");
		System.out.println("---------------");
		Netflix.sortBySubcriptionDes();
		Netflix.showNetflixData();
//	netflix.acceptProperties();
//	netflix.displayData();
	}
}
