package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestEmployee {

	public static void main(String[] args) {
		List<Employee> empList = new ArrayList<>();
		Employee e1 = new Employee(1, "suresh", 67000, 83, 7878787878L);
		Employee e2 = new Employee(2, "koushik", 37000, 27, 9878787878L);
		Employee e3 = new Employee(3, "ramesh", 97000, 32, 8978787878L);
		Employee e4 = new Employee(4, "mastro", 78000, 13, 998787878L);

		empList.add(e1);
		empList.add(e2);
		empList.add(e3);
		empList.add(e4);

		Collections.sort(empList);

		for (Employee emp : empList) {
			System.out.println(emp);
		}
	}

}
