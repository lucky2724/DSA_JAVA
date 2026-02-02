package com.day23sortColours;

import java.util.Arrays;

public class BetterApproch {
	public static void main(String[] args) {
		int[] arr = { 2, 0, 2, 1, 1, 0 };

		int zeros = 0;
		int ones = 0;
		int twos = 0;

		for (int i : arr) {
			if (i == 0) {
				zeros++;
			} else if (i == 1) {
				ones++;
			} else {
				twos++;
			}
		}

		int idx = 0;

		for (int i = 0; i < zeros; i++) {
			arr[idx++] = 0;
		}

		for (int i = 0; i < ones; i++) {
			arr[idx++] = 1;
		}

		for (int i = 0; i < twos; i++) {
			arr[idx++] = 2;
		}

		System.out.println(Arrays.toString(arr));

	}
}
