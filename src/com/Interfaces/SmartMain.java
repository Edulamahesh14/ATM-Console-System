package com.Interfaces;

public class SmartMain {

	public static void main(String[] args) {
		SmartPhone sp = new SmartPhone();
		sp.takePhoto();
		sp.playMusic();
		sp.recordVideo();
		sp.volume();

		Camera.cameraInfo();
		MusicPlayer.djsound();

//		    		 Type          Override Needed    Access Using
//				abstract method  	YES	               object/reference
//				default method  	NO	                object/reference
//				static method   	NO	                Interface name
	}

}
