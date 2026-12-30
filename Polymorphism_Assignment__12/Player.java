package com.tka.polymorphism_4;

import java.util.Scanner;

public class Player {
	
		private String name;
		private int volume;

		public Player() {
			super();
		}

		public Player(String name, int volume) {
			super();
			this.name = name;
			this.volume = volume;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public int getVolume() {
			return volume;
		}

		public void setVolume(int volume) {
			this.volume = volume;
		}

		public void acceptPlayerData(Scanner sc) {
			System.out.println("Enter Player Name:");
			setName(sc.nextLine());

			System.out.println("Enter Volume:");
			setVolume(sc.nextInt());
			sc.nextLine(); 
		}

		public void displayPlayerData() {
			System.out.println("Player Name: " + getName());
			System.out.println("Volume: " + getVolume());
		}
}
