package com.tka.polymorphism_2;

import java.util.Scanner;

public class Dog extends Animal {
	private String breed;
	private boolean isVaccinated;

	public Dog() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Dog(String name, String color, int numberOfLegs, String breed, boolean isVaccinated) {
		super(name, color, numberOfLegs);
		this.breed = breed;
		this.isVaccinated = isVaccinated;
	}

	public String getBreed() {
		return breed;
	}

	public void setBreed(String breed) {
		this.breed = breed;
	}

	public boolean isVaccinated() {
		return isVaccinated;
	}

	public void setVaccinated(boolean isVaccinated) {
		this.isVaccinated = isVaccinated;
	}

	@Override
	public void acceptAnimalData(Scanner sc) {
		super.acceptAnimalData(sc);
		sc.nextLine();
		System.out.println("Enter breed of Dog");
		setBreed(sc.nextLine());
		System.out.println("Is dog vaccinated");
		setVaccinated(sc.nextBoolean());
	}
	
	@Override
	public void displayAnimalData() {
		super.displayAnimalData();
		System.out.println("Breed of Dog:"+getBreed());
		System.out.println("Vaccinated:"+isVaccinated());
	}
}
