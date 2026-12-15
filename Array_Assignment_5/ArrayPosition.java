package com.tka.array_task;

import java.util.Scanner;

public class ArrayPosition {
	private static Scanner sc = new Scanner(System.in);
	private static int arr[] = new int[7];
	
  public static void arrayFromKPosition(int position) {
	  int start= position-1;
	  for(int i=start;i<arr.length;i++) {
			 System.out.print(arr[i]+" ");
	  }
	  for(int i=0;i<start;i++) {
		  System.out.print(arr[i]+" ");
	  }
  }
  
  public static void acceptData() {
	  System.out.println("Enter data in array");
	  for(int i=0;i<arr.length;i++) {
		  arr[i]=sc.nextInt();
	  }
  }
}
