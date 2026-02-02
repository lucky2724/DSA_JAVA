package com.day16movezeros;

import java.util.Arrays;

public class BruteForce {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = { 0, -4, 0, 5, 0, 1, 0, 3, 12 };

		int[] ans = new int[arr.length];

		int j = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				ans[j] = arr[i];
				j++;
			}
		}

		System.out.println(Arrays.toString(ans));
	}
}
