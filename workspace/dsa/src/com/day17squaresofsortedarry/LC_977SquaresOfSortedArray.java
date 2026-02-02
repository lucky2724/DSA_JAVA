package com.day17squaresofsortedarry;

import java.util.Arrays;

public class LC_977SquaresOfSortedArray {
	public static void main(String[] args) {
		System.out.println("main method started");

		int[] arr = { -4,-3, -1, 0, 3, 10 };

		int l = 0;
		int r = arr.length - 1;

		int ans[] = new int[arr.length];

		int idx = arr.length - 1;

		while (l <= r) {
			if (Math.abs(arr[l]) >= Math.abs(arr[r])) {
				ans[idx] = arr[l] * arr[l];
				l++;
			} else {
				ans[idx] = arr[r] * arr[r];
				r--;
			}
			idx--;
		}

		System.out.println(Arrays.toString(ans));
	}
}
