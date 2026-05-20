package com.Interfaces;

public interface MusicPlayer {

	void playMusic();

	default void volume() {
		System.out.println("Music volume adjusted");
	}

	static void djsound() {
		System.out.println("DJ sound base is very vast");
	}
}
