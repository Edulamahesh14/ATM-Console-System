package com.Interfaces;

public interface Camera {

	void takePhoto();

	default void recordVideo() {
		System.out.println("Camera can record video");
	}

	static void cameraInfo() {
		System.out.println("Camera version 1.0");
	}
}
