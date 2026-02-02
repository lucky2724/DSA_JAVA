package com.day17squaresofsortedarry;

import java.util.Arrays;

public class BruteForce {
	public static void main(String[] args) {
		System.out.println("main method sorted");
		
		int arr[] = { -4, -1, 0, 3, 10 };

		for (int i = 0; i < arr.length; i++) {
			arr[i] = arr[i] * arr[i];
		}

		Arrays.sort(arr);

		System.out.println(Arrays.toString(arr));
	}
}
