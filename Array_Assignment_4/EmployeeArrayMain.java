package com.tka.practice_array_2;

import com.tka.practice_5.Employee;

public class EmployeeArrayMain {
public static void main(String[] args) {
	EmployeeArray emp[] = new EmployeeArray[5];
	EmployeeArray employe =new EmployeeArray();
	
	EmployeeArray.enteredEmployedata();
	System.out.println("Original employee list");
	EmployeeArray.displayStudentData();
	
	System.out.println("-------------------");
	EmployeeArray.sortEmployeeBySalary();
	System.out.println("Sort in Ascending order by salary");
	EmployeeArray.displayStudentData();
	
	System.out.println("--------------------");
	EmployeeArray.sortEmployeeByAge();
	System.out.println("sort in Descending order by age");
	EmployeeArray.displayStudentData();
	}
}
