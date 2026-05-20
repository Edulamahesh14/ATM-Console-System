package com.collections;

import java.util.Map;
import java.util.WeakHashMap;

class Hello {

	@Override
	public String toString() {
		return "Hello";
	}

	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalized method Called!!");
	}

}

public class TestCollectionDemo22 {

	public static void main(String[] args) throws InterruptedException {
		Map<Object, String> map = new WeakHashMap<>();
		Hello h = new Hello();
		map.put(h, "Vcube");
		System.out.println(map);

		h = null;
		System.gc();
		Thread.sleep(1000);
		System.out.println(map);
	}

}
