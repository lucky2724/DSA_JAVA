package com.day13twopointerapproch;

import java.util.Arrays;

public class TwoSumBruteForce {
	static int[] twoSum(int arr[], int target) {
		int[] ans = new int[2];

		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] + arr[j] == target) {
					ans[0] = i;
					ans[1] = j;
					break;
				}
			}
		}

		return ans;
	}

	public static void main(String[] args) {
		System.out.println("main method started");

		int arr[] = { 1, 4, 6, 8, 10, 9, 16 };
		int target = 15;

		int ans[] = twoSum(arr, target);

		System.out.println(Arrays.toString(ans));
	}
}
