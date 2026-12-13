package com.tka.practice_array_2;

import java.util.Scanner;

public class EmployeeArray {
	private static Scanner sc = new Scanner(System.in);
	private static EmployeeArray em[] = new EmployeeArray[5];

	private int empId;
	private String empName;
	private int empAge;
	private double salary;

	public EmployeeArray() {

	}

	public EmployeeArray(int id, String name, int age, double s) {
		setEmpId(id);
		setEmpName(name);
		setEmpAge(age);
		setSalary(s);
		showEmployeeDetails();

	}

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int id) {
		empId = id;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String name) {
		empName = name;
	}

	public int getEmpAge() {
		return empAge;
	}

	public void setEmpAge(int age) {
		empAge = age;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double s) {
		salary = s;
	}

	public static void enteredEmployedata() {
		for (int i = 0; i < em.length; i++) {
			em[i] = new EmployeeArray();
			em[i].acceptEmployeeData();
		}
	}

	public static void displayStudentData() {
		int i = 0;
		while (i < em.length) {
			em[i].showEmployeeDetails();
			i++;
		}
	}

	//in ascending
	public static  void sortEmployeeBySalary() {
		for (int i = 0; i < em.length; i++) {
			for (int j = i + 1; j < em.length; j++) {
				if (em[i].getSalary() > em[j].getSalary()) {
					EmployeeArray employee = em[i];
					em[i] = em[j];
					em[j] = employee;
				}
			}
		}
	}
	
	//in descending
	public static  void sortEmployeeByAge() {
		for (int i = 0; i < em.length; i++) {
			for (int j = i + 1; j < em.length; j++) {
				if (em[i].getEmpAge() < em[j].getEmpAge()) {
					EmployeeArray employee = em[i];
					em[i] = em[j];
					em[j] = employee;
				}
			}
		}
	}

	public void acceptEmployeeData() {
		System.out.println("Enter employee Id");
		setEmpId(sc.nextInt());
		 sc.nextLine();
		System.out.println("Enter employee name");
		setEmpName(sc.next());
		sc.nextLine();
		System.out.println("Enter employee age");
		setEmpAge(sc.nextInt());
		System.out.println("Enter employee salary");
		setSalary(sc.nextDouble());
	}

	public void showEmployeeDetails() {
		System.out.println("Employee Id:" + getEmpId());
		System.out.println("Employee name:" + getEmpName());
		System.out.println("Employee age:" + getEmpAge());
		System.out.println("Employee salary:" + getSalary());
	}

}
