package com.day27slidingWindow_TwoPointers;

public class MinimalSubArrayWIthCondition {
	public static void main(String[] args) {
		System.out.println("main method stated..");

		int[] arr = { 2, 3, 1, 2, 4, 3 };

		int k = 8;

		int j = 0;

		int sum = 0;

		int minSubArrayLen = Integer.MAX_VALUE;

		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];

			while (sum >= k) {
				minSubArrayLen = Math.min(minSubArrayLen, i - j + 1);
				sum -= arr[j];
				j++;
			}
		}

		if (minSubArrayLen == Integer.MAX_VALUE) {
			System.out.println(0);
		} else {
			System.out.println(minSubArrayLen);
		}

	}
}
