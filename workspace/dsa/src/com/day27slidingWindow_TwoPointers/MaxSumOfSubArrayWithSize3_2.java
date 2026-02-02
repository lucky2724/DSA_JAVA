package com.day27slidingWindow_TwoPointers;

public class MaxSumOfSubArrayWithSize3_2 {
	public static void main(String[] args) {
		int[] arr = { 2, 1, 5, 1, 3, 2 };

		int k = 3;

		int n = arr.length;
		int sum = 0;
		int maxSum = 0;

		int i = 0;
		int j = 0;

		while (j < k) {
			sum += arr[i];
			j++;
		}

		while (j < n) {
			sum += arr[j];
			sum -= arr[i];

			maxSum = Math.max(maxSum, sum);
			i++;
			j++;
		}

		System.out.println(maxSum);
	}
}
