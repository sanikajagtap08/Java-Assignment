package com.tka.practice_array_2;

import java.util.Scanner;

public class SecondLargestElement {

	private static Scanner sc = new Scanner(System.in);

	public void acceptData(int a[]) {
		System.out.println("Enter elements in array");
		for (int i = 0; i < a.length; i++) {
			a[i] = sc.nextInt();
		}
	}

	public void displayData(int d[]) {
		for (int i = 0; i < d.length; i++) {
			System.out.println(d[i]);
		}
	}

	public void secodLargestElementInArray(int sl[]) {
		int largest = sl[0], second_largest = sl[0];
		for (int i = 0; i < sl.length; i++) {
			if (sl[i] > largest) {
				second_largest = largest;
				largest = sl[i];
			} else if (sl[i] > second_largest && sl[i] != largest) {
				second_largest = sl[i];
			}
		}
		System.out.println("Second largest element = " + second_largest);
	}

	public void secodSmallestElementInArray(int sm[]) {
		int smallest = sm[0], second_smallest = sm[0];
		for (int i = 0; i < sm.length; i++) {
			if (sm[i] < smallest) {
				second_smallest = smallest;
				smallest = sm[i];
			} else if (sm[i] < second_smallest && sm[i] != smallest) {
				second_smallest = sm[i];
			}
		}
		System.out.println("Second smallet element = " + second_smallest);
	}
}