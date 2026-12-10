package com.tka.constructor_and_array_task;

public class DivisibilityCheckMain {
public static void main(String[] args) {

	int arr[] = new int[5];
	DivisibilityCheck obj = new DivisibilityCheck();
	obj.accept(arr);
	obj.display(arr);
	System.out.println("Sum of array elements:"+obj.sumOfElement(arr));

}
}
