package com.tka.constructor_2;

public class CounterMain {
	public static void main(String[] args) {
		Counter count1 = new Counter();
		Counter count2 = new Counter();
		Counter count3 = new Counter();

		System.out.println("Total objects created: " + Counter.getCount());
	}
}
