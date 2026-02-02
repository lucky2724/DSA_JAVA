package com.day28MaxSmSizek;

public class OptimalSlidingWindow {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int[] arr = { 1, 4, 2, 10, 23, 3, 1, 0, 10 };

		int k = 4;

		int l = 0;

		int sum = 0;

		int maxSum = 0;

		for (int r = 0; r < arr.length; r++) {
			sum += arr[r];

			if (r - l == k) {
				sum -= arr[l];
				l++;
			}

			maxSum = Math.max(maxSum, sum);
		}

		System.out.println(maxSum);
	}
}
