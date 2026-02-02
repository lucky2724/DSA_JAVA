package com.day13twopointerapproch;

import java.util.Arrays;

public class TwoSum {
	static int[] twoSum(int arr[], int target) {
		int l = 0;
		int r = arr.length - 1;

		int ans[] = new int[2];

		while (l < r) {
			int sol = arr[l] + arr[r];
			if (sol == target) {
				ans[0] = l;
				ans[1] = r;
				break;
			} else if (sol > target) {
				r--;
			} else {
				l++;
			}
		}

		return ans;
	}

	public static void main(String[] args) {
		System.out.println("main method started");

		int arr[] = { 1, 4, 6, 8, 9, 10, 16 };
		int target = 15;

		int[] ans = twoSum(arr, target);

		System.out.println(Arrays.toString(ans));
	}
}
