package com.collections;

import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class TestCollectionDemo23 {

	public static void main(String[] args) {
		Map<String, String> m = new ConcurrentHashMap<>();
		m.put("j2se", "Core java");
		m.put("j2ee", "Advance java");
		m.put("frameworks", "Spring,Spring boot,microservices");
		m.put("DAO", "JDBC,Hibernate&JPA");

//		System.out.println(m);

		Set<Entry<String, String>> entries = m.entrySet();

		for (Entry<String, String> entry : entries) {
			System.out.println(entry.getKey() + "-->" + entry.getValue());
			m.put("UI", "HTMl,CSS,JS");
		}

		System.out.println(m);

	}

}
