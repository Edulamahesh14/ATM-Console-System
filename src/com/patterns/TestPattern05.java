package com.patterns;

//####  
//****
//####
//****
public class TestPattern05 {
//	i → controls rows (which line you're on)
//	j → controls columns (what you print inside that line)

	public static void main(String[] args) {

		for (int i = 1; i <= 4; i++) {
			for (int j = 1; j <= 4; j++) {
				if (i % 2 == 0) {
					System.out.print("*");
				} else {
					System.out.print("#");
				}
			}
			System.out.println();
		}
	}

}
