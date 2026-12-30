package com.tka.polymorphism_4;

import java.util.Scanner;

public class AudioPlayer extends Player{
	private String songName;
	private String singer;

	public AudioPlayer() {
		super();
	}

	public AudioPlayer(String name, int volume, String songName, String singer) {
		super(name, volume);
		this.songName = songName;
		this.singer = singer;
	}

	public String getSongName() {
		return songName;
	}

	public void setSongName(String songName) {
		this.songName = songName;
	}

	public String getSinger() {
		return singer;
	}

	public void setSinger(String singer) {
		this.singer = singer;
	}

	@Override
	public void acceptPlayerData(Scanner sc) {
		super.acceptPlayerData(sc);

		System.out.println("Enter Song Name:");
		setSongName(sc.nextLine());

		System.out.println("Enter Singer Name:");
		setSinger(sc.nextLine());
	}

	@Override
	public void displayPlayerData() {
		super.displayPlayerData();
		System.out.println("Song Name: " + getSongName());
		System.out.println("Singer: " + getSinger());
	}
}
