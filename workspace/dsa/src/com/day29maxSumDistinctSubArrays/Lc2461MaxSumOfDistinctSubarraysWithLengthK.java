package com.day29maxSumDistinctSubArrays;

import java.util.HashSet;

public class Lc2461MaxSumOfDistinctSubarraysWithLengthK {
	static int maxSum(int arr[], int k) {
		int l = 0;

		int ans = 0;

		int sum = 0;

		HashSet<Integer> hs = new HashSet<>();

		for (int i = 0; i < arr.length; i++) {
			while (hs.contains(arr[i])) {
				hs.remove(arr[l]);
				sum -= arr[l];
				l++;
			}

			hs.add(arr[i]);
			sum += arr[i];

			if (i - l + 1 == k) {
				ans = Math.max(ans, sum);
				hs.remove(arr[l]);
				sum -= arr[l];
				l++;
			}
		}
		return ans;
	}

	public static void main(String[] args) {
		System.out.println("main method started");

		int[] arr = { 1, 5, 4, 2, 9, 9, 9 };

		int k = 3;

		System.out.println(maxSum(arr, k));
	}
}
