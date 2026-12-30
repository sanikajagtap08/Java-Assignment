package com.tka.polimorphism;

import java.util.Scanner;

public class TableMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		DininigTable dining = new DininigTable();
		dining.acceptTableData(sc);
		dining.displayTableData();

		StudyTable study = new StudyTable();
		study.acceptTableData(sc);
		study.displayTableData();

		ConferenceTable conference = new ConferenceTable();
		conference.acceptTableData(sc);
		conference.displayTableData();

		OfficeTable office = new OfficeTable();
		office.acceptTableData(sc);
		office.displayTableData();
	}
}
