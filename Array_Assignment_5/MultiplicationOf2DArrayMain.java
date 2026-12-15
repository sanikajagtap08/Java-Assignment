package com.tka.array_task;

public class MultiplicationOf2DArrayMain {
	public static void main(String[] args) {
	
	int arr[][] = new int[3][3];
	int arr2[][] = new int[3][3];
	int arr3[][] = new int[3][3];
	
	MultiplicationOf2DArray obj = new MultiplicationOf2DArray();

    obj.acceptData(arr);
    obj.acceptData(arr2);
    obj.showData(arr);
    obj.showData(arr2);

    obj.multiplicationOfArray(arr, arr2, arr3);
    obj.showData(arr3);
}
}