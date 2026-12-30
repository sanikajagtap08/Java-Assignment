package com.tka.polymorphism_4;

import java.util.Scanner;

public class PlayerMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("--- Audio Player ---");
		AudioPlayer audio = new AudioPlayer();
		audio.acceptPlayerData(sc);
		audio.displayPlayerData();

		System.out.println("\n--- Video Player ---");
		VideoPlayer video = new VideoPlayer();
		video.acceptPlayerData(sc);
		video.displayPlayerData();
	}
}
