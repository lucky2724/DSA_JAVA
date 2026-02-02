package com.day27slidingWindow_TwoPointers;

public class LongestSubArrayWithCondition {
	public static void main(String[] args) {

		int[] arr = { 2, 5, 3, 7, 3, 4 };
		
		int k=10;

		int n = arr.length;

		int j = 0;

		int sum = 0;

		int len = 0;

		for (int i = 0; i < n; i++) {
			sum += arr[i];

			if (sum > k) {
				sum -= arr[j];
				j++;
			}

			len = Math.max(len, i - j + 1);
		}

		System.out.println("Longest Sub Array length : " + len);
	}
}
