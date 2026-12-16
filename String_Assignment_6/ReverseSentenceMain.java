package com.tka.string_task_1;

import java.util.Scanner;

public class ReverseSentenceMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ReverseSentence obj = new ReverseSentence();

		System.out.println("Enter a String");
		String str = sc.nextLine();

		obj.reverseSentence(str);
		obj.reverseEachWord(str);
		obj.removeSpace(str);
		obj.removeSpecialChar(str);
		obj.capitalizeFirstLetter(str);
	}
}
