package com.contructor;

public class Device {
    //declare variables
	int deviceId;
	String deviceName;

	//no-arg constructor
	Device(){
		deviceId = -1;
		deviceName = "Unknown Device";
		System.out.println("Device default constructor executed");
	}

	//parameterized constructor
	Device(int deviceId, String deviceName) {
		this.deviceId =deviceId;
		this.deviceName =deviceName;
		System.out.println("Device parameterized constructor executed");
	}

	//Instance method
	void display(){
		System.out.println("Device ID:"+deviceId);
		System.out.println("Device Name:"+deviceName);

	}

	public static void main(String[] args) {
		Device d1 = new Device();
		Device d2 = new Device(501, "Smart Watch");
         d1.display();
         d2.display();

	}

}
