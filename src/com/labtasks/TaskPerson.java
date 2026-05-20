package com.labtasks;

public class TaskPerson {
	private int id;
	private String name;
	private final String country;
	private final int country_id;

	TaskPerson(String country, int country_id) {
		this.country = country;
		this.country_id = country_id;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCountry() {
		return country;
	}

	public int getCountry_id() {
		return country_id;
	}

}
