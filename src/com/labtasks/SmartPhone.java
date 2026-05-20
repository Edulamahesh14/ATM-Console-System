package com.labtasks;

public class SmartPhone implements Camera, Musicplayer {

	@Override
	public void playmusic() {
		System.out.println("Smartphone can play music");
	}

	@Override
	public void takephoto() {
		System.out.println("Smartphone can take a photo");
	}

}
