package com.day05arrays;

import java.util.Arrays;

public class CountEvenandOdd {
	public static void main(String[] args) {
		System.out.println("main method started !!!");

		int arr[] = { 5, 8, 3, 9, 2, 7, 4 };

		int even = 0;
		int odd = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				even++;
			} else {
				odd++;
			}
		}

		int[] ans = new int[2];

		ans[0] = even;
		ans[1] = odd;

		System.out.println(Arrays.toString(ans));

	}
}
