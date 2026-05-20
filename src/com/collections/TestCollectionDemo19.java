package com.collections;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class TestCollectionDemo19 {
	public static void main(String[] args) {
		Map<Integer, String> m = new LinkedHashMap<>();
//		Map<Integer, String> m = new HashMap<>();
		m.put(7, "Dhoni");
		m.put(45, "Rohith");
		m.put(18, "Virat");

		System.out.println(m.put(30, "Cummins"));// null
		System.out.println(m.put(30, "Srikanth"));// Cummins

		System.out.println(m.keySet());
		System.out.println(m.values());

		System.out.println(m.containsKey(18));
		System.out.println(m.containsKey(20));

		System.out.println(m.containsValue("Virat"));

		m.remove(30);

		Set<Entry<Integer, String>> entries = m.entrySet();

		for (Entry entry : entries) {
			System.out.println(entry.getKey() + " : " + entry.getValue());
		}

		Map<String, String> m1 = new HashMap<>();
		m1.put("CSK", "Chennai");
		m1.put("SRH", "Hyderabad");
		m1.put("RCB", "Bangalore");
		m1.put("LSG", "lacknow");

		System.out.println(m1);
		System.out.println(m);

	}
}
