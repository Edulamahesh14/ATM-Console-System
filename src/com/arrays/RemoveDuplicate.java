package com.arrays;

public class RemoveDuplicate {
//remove duplicate and sort the order
	public static void main(String[] args) {
		int[] n = { 10, 20, 20, 30, 3, 4, 5 };

		for (int i = 0; i < n.length; i++) {
			boolean alreadyExists = false;

			for (int j = 0; j < i; j++) {
				if (n[i] == n[j]) { // 20==10 ->false i=1,j=0
					// 20==20 and 10==20 ->true i=2,j=0, j=1
					// You only look backward
					// 30==10 ,30==20, i=3,j=0 ,i=2,j=1 ,i=1,j=2
					alreadyExists = true;
					break;
				}
			}
			if (!alreadyExists) {
				System.out.print(n[i] + " ");
			}

		}

	}

}
//i value   j values
//i = 0		none
//i = 1	  	j = 0
//i = 2  	j = 0,1
//i = 3		j = 0,1,2
