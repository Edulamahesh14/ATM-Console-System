package com.labtasks;

import java.util.Random;

public class TaskCoinHeadsTails {

	public static void main(String[] args) {
		Random r = new Random();

		boolean Isheads;

		Isheads = r.nextBoolean();
		System.out.println(Isheads);

		if (Isheads) {
			System.out.println("Heads");
		} else {
			System.out.println("Tails");
		}
	}

}
