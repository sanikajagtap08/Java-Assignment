package com.tka.inheritance_task_1;

import java.util.Scanner;

public class MetalMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Gold gold = new Gold();
		gold.acceptGoldData(sc);
		gold.displayGoldData();
	}
}
