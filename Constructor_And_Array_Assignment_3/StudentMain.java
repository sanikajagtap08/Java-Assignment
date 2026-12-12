package com.tka.constructor_and_array_task;

public class StudentMain {
	public static void main(String[] args) {
		Student student = new Student();
		System.out.println("-------------");
		Student student1 = new Student("Radha", 23, "Nagpur", "Female");
        student1.showStudentData();
	}
}
