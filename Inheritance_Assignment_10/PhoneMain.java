package com.tka.has_a_relation_task1;

import java.util.Scanner;

public class PhoneMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		CellPhone cell = new CellPhone();
		cell.acceptCellPhoneData(sc);
		cell.displayCellPhoneData();

		LandLinePhone line = new LandLinePhone();
		line.acceptLandLinePhoneData(sc);
		line.displayLandLinePhoneData();

		SmartPhone smart = new SmartPhone();
		smart.acceptSmartPhoneData(sc);
		smart.displaySmartPhoneData();

	}
}
