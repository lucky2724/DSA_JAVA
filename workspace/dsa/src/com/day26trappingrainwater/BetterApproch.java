package com.day26trappingrainwater;

import java.util.Arrays;

public class BetterApproch {
	public static void main(String[] args) {
		int[] arr = { 3, 0, 1, 0, 4, 0, 2 };

		int[] lMax = new int[arr.length];
		int[] rMax = new int[arr.length];

		lMax[0] = arr[0];
		for (int i = 1; i < arr.length; i++) {
			lMax[i] = Math.max(lMax[i - 1], arr[i]);
		}

		rMax[rMax.length - 1] = arr[arr.length - 1];
		for (int i = arr.length - 2; i >= 0; i--) {
			rMax[i] = Math.max(rMax[i + 1], arr[i]);
		}

		int ans = 0;
		for (int i = 1; i < arr.length-1; i++) {
			ans += Math.min(lMax[i], rMax[i]) - arr[i];
		}

		System.out.println(ans);

		System.out.println(Arrays.toString(lMax));
		System.out.println(Arrays.toString(rMax));

	}
}
