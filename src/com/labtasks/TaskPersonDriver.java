package com.labtasks;

public class TaskPersonDriver {

	public static void main(String[] args) {
		TaskPerson t = new TaskPerson("INDIA", 91);

		t.setId(101);
		System.out.println("Id:" + t.getId());

		t.setName("Prashanth");
		System.out.println("Name :" + t.getName());

		System.out.println("Country:" + t.getCountry());
		System.out.println("Country_id:" + t.getCountry_id());

	}

}
