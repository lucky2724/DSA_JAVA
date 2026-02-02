package com.day28MaxSmSizek;

public class MaxSumSubArrayofSizeK {
	public static void main(String[] args) {

		int[] arr = { 1, 4, 2, 10, 23, 3, 1, 0, 10 };

		int k = 4;

		int n = arr.length;

		int maxSum = 0;

		for (int i = 0; i <= n - k; i++) {
			int sum = 0;
			for (int j = i; j < i + k; j++) {
				sum += arr[j];
			}
			maxSum = Math.max(maxSum, sum);
		}

		System.out.println(maxSum);
	}
}
