package com.day26trappingrainwater;

public class Lc42_TrappingrainWater {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int[] arr = { 3, 0, 1, 0, 4, 0, 2 };

		int ans = 0;

		for (int i = 1; i < arr.length - 1; i++) {
			int lMax = 0;
			int rMax = 0;

			for (int j = 0; j <= i; j++) {
				lMax = Math.max(arr[j], lMax);
			}

			for (int k = i; k < arr.length; k++) {
				rMax = Math.max(arr[k], rMax);
			}

			ans += Math.min(rMax, lMax) - arr[i];
		}

		System.out.println(ans);

	}
}
