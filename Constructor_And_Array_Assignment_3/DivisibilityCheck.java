package com.tka.constructor_and_array_task;

import java.util.Scanner;

public class DivisibilityCheck {
	private static Scanner sc = new Scanner(System.in);

	public boolean isDivisible(int num) {

		if (num % 3 == 0 && num % 5 == 0) {
			return true;
		} else {
			return false;
		}
	}

	public void accept(int a[]) {
		System.out.println("Enter elements of array");
		int i = 0;
		while (i < a.length) {
			int num = sc.nextInt();

			if (isDivisible(num)) {
				a[i] = num;
				i++;
			} else {
				System.out.println("Please enter valid numbers that are divisible by 3 and 5");
			}
		}
	}
	
	public void display(int n[]) {
		System.out.println("Elements divisible by 3 and 5");
		for (int i = 0; i < n.length; i++) {
			System.out.println(n[i]);
		}
	}
	
	public int sumOfElement(int s[]) {
		int sum=0;
		for(int i=0;i<s.length;i++) {
			sum=sum+s[i];
		}
		return sum;
	}
}
