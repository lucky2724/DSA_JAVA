package com.day25TwopointersProblems;

import java.util.Arrays;

public class Lc167TWOSUm {
	static int[] twoSum(int[] arr, int target) {
		int[] ans = new int[2];

		int l = 0;
		int r = arr.length - 1;

		while (l < r) {
			int sum = arr[l] + arr[r];
			if (sum == target) {
				ans[0] = l + 1;
				ans[1] = r + 1;
				return ans;
			} else if (arr[l] + arr[r] > target) {
				r--;
			} else {
				l++;
			}
		}

		return ans;
	}

	public static void main(String[] args) {
		int[] arr = { 2, 7, 11, 15 };
		int target = 9;

		int[] ans = twoSum(arr, target);

		System.out.println(Arrays.toString(ans));
	}
}
