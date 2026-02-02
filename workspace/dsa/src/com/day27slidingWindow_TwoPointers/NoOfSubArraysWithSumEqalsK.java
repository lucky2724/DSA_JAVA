package com.day27slidingWindow_TwoPointers;

public class NoOfSubArraysWithSumEqalsK {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 1, 3, 1 };

		int k = 7;

		int j = 0;

		int sum = 0;

		int count = 0;

		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];

			while (sum > k) {
				sum -= arr[j];
				j++;
			}

			if (sum == k) {
				count++;
			}
		}

		System.out.println(count);
	}
}
