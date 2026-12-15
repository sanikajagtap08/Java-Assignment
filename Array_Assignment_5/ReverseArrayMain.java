package com.tka.array_task;

public class ReverseArrayMain {
public static void main(String[] args) {
	int arr[] = new int[8];

	ReverseArray obj = new ReverseArray();

	obj.acceptData(arr);

	System.out.println("Original array:");
	obj.showData(arr);

	obj.reverseArray(arr);

	System.out.println("Reversed array:");
	obj.showData(arr);
}
}
