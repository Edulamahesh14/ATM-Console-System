package com.collections;

public class Mobile {
	String mobileName;
	String mobileversion;
	int mobileId;
	double price;

	@Override
	public String toString() {
		return "Mobile [mobileName=" + mobileName + ", mobileversion=" + mobileversion + ", mobileId=" + mobileId
				+ ", price=" + price + "]";
	}

	public Mobile(String mobileName, String mobileversion, int mobileId, double price) {
		super();
		this.mobileName = mobileName;
		this.mobileversion = mobileversion;
		this.mobileId = mobileId;
		this.price = price;
	}

	public String getMobileName() {
		return mobileName;
	}

	public void setMobileName(String mobileName) {
		this.mobileName = mobileName;
	}

	public String getMobileversion() {
		return mobileversion;
	}

	public void setMobileversion(String mobileversion) {
		this.mobileversion = mobileversion;
	}

	public int getMobileId() {
		return mobileId;
	}

	public void setMobileId(int mobileId) {
		this.mobileId = mobileId;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

}
