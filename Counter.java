package com.tka.constructor_2;

import java.util.Scanner;

public class Counter {
	private static int count = 0;

	Counter() {
		count++;
	}

	public static void setCount(int c) {
		count = c;
	}

	public static int getCount() {
		return count;
	}

}
