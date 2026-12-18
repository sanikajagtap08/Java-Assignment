package com.tka.string_task_2;

import java.util.Scanner;

public class PanagramMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Panagram p = new Panagram();
		System.out.println("Enter a String");
		String str = sc.nextLine();
		System.out.println(p.checkPanagram(str));
	}
}
