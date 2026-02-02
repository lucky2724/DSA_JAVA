package com.day33MaxConsecutiveOnes;

public class Lc1004MaxConsecutiveOnes_III {
	public static void main(String[] args) {
		System.out.println("main method started..f");

		int[] arr = { 1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0 };

		int k = 2;

		int l = 0;

		int ans = 0;

		int temp = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == 0) {
				temp++;
			}

			while (temp > k) {
				if (arr[l] == 0) {
					temp--;
				}
				l++;
			}

			ans = Math.max(ans, i - l + 1);

		}

		System.out.println(ans);
	}
}
