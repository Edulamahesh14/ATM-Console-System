package com.Interfaces;

public class SmartPhone implements Camera, MusicPlayer {

	@Override
	public void playMusic() {
		System.out.println("music player will sounds good");
	}

	@Override
	public void takePhoto() {
		System.out.println("camera will take a photo");
	}
}
