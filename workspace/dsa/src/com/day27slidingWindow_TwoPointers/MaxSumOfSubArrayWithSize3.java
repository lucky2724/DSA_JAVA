package com.day27slidingWindow_TwoPointers;

public class MaxSumOfSubArrayWithSize3 {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int[] arr = { 2, 1, 5, 1, 3, 2 };
		
		int k = 3;

		int n = arr.length;

		int j = 0;
		int sum = 0;
		int max = 0;

		for (int i = 0; i < n; i++) {
			sum += arr[i];

			if (i - j == k) {
				sum -= arr[j];
				j++;
			}

			max = Math.max(max, sum);
		}

		System.out.println(max);
	}
}
