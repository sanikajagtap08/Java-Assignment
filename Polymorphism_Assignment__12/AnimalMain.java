package com.tka.polymorphism_2;

import java.util.Scanner;

public class AnimalMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Dog dog = new Dog();
		dog.acceptAnimalData(sc);
		dog.displayAnimalData();

		Tiger tiger = new Tiger();
		tiger.acceptAnimalData(sc);
		tiger.displayAnimalData();

		Cow cow = new Cow();
		cow.acceptAnimalData(sc);
		cow.displayAnimalData();
	}
}
