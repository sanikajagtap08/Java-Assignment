package com.tka.practice_array_2;

import java.lang.reflect.Array;

public class SecondLargestElementMain {
	public static void main(String[] args) {
		int arr[] = new int[5];
		SecondLargestElement second = new SecondLargestElement();
		second.acceptData(arr);

		second.secodLargestElementInArray(arr);
		second.secodSmallestElementInArray(arr);

	}
}
