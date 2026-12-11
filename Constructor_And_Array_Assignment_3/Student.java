package com.tka.constructor_and_array_task;

import java.util.Scanner;

public class Student {
	 private static Scanner sc = new Scanner(System.in);

	private String name;
	private int age;
	private String city, gender;

	public Student() {
		acceptStudentData();
		showStudentData();
	}

	public Student(String n, int a, String c, String g) {
		setName(n);
		setAge(a);
		setCity(c);
		setGender(g);
		showStudentData();
	}

	public String getName() {
		return name;
	}

	public void setName(String n) {
		name = n;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int a) {
		age = a;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String c) {
		city = c;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String g) {
		gender = g;
	}

	public void acceptStudentData() {
		System.out.println("Enter Student name");
		setName(sc.next());
		System.out.println("Enter student age");
		setAge(sc.nextInt());
		System.out.println("Enter City of student");
		setCity(sc.next());
		sc.nextLine();
		System.out.println("Enter gender of Student");
		setGender(sc.next());
	}

	public void showStudentData() {
		System.out.println("Student name:" + getName());
		System.out.println("Student age:" + getAge());
		System.out.println("Student city:" + getCity());
		System.out.println("Student gender:" + getGender());
	}
}
