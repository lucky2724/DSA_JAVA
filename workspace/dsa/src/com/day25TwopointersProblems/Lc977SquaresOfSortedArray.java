package com.day25TwopointersProblems;

import java.util.Arrays;

public class Lc977SquaresOfSortedArray {

	static int[] sqauresOSA(int[] arr) {
		int l = 0;
		int r = arr.length - 1;

		int[] ans = new int[arr.length];

		int idx = arr.length-1;

		while (l <= r) {
			if (Math.abs(arr[l]) > Math.abs(arr[r])) {
				ans[idx--]=arr[l]*arr[l];
				l++;
			}else {
				ans[idx--]=arr[r]*arr[r];
				r--;
			}
		}
		
		return ans;
	}

	public static void main(String[] args) {
		int[] arr = { -4, -1, 0, 3, 10 };
		
		System.out.println(Arrays.toString(sqauresOSA(arr)));
	}
}
