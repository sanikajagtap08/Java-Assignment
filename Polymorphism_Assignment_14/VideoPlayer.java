package com.tka.polymorphism_4;

import java.util.Scanner;

public class VideoPlayer extends Player{
	private String videoTitle;
	private String quality;

	public VideoPlayer() {
		super();
	}

	public VideoPlayer(String name, int volume, String videoTitle, String quality) {
		super(name, volume);
		this.videoTitle = videoTitle;
		this.quality = quality;
	}

	public String getVideoTitle() {
		return videoTitle;
	}

	public void setVideoTitle(String videoTitle) {
		this.videoTitle = videoTitle;
	}

	public String getQuality() {
		return quality;
	}

	public void setQuality(String quality) {
		this.quality = quality;
	}

	@Override
	public void acceptPlayerData(Scanner sc) {
		super.acceptPlayerData(sc);

		System.out.println("Enter Video Title:");
		setVideoTitle(sc.nextLine());

		System.out.println("Enter Quality (e.g., 720p, 1080p):");
		setQuality(sc.nextLine());
	}

	@Override
	public void displayPlayerData() {
		super.displayPlayerData();
		System.out.println("Video Title: " + getVideoTitle());
		System.out.println("Quality: " + getQuality());
	}
}
