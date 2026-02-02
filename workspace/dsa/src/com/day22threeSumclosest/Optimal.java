package com.day22threeSumclosest;

import java.util.Arrays;

public class Optimal {
	public static void main(String[] args) {

		int arr[] = { -1, 2, 1, -4 };

		int target = 1;

		Arrays.sort(arr);

		int closestSum = 0;
		int gap = Integer.MAX_VALUE;

		for (int i = 0; i < arr.length - 2; i++) {
			int j = i + 1;
			int k = arr.length - 1;

			while (j < k) {
				int sum = arr[i] + arr[j] + arr[k];
				if (sum > target) {
					k--;
					if (gap > sum - target) {
						gap = sum - target;
						closestSum = sum;
					}
				} else if (target > sum) {
					j++;
					if (gap > target - sum) {
						gap = target - sum;
						closestSum = sum;
					}
				} // WWRONG CODE
			}
		}

		System.out.println("Closest Sum : " + closestSum);
	}
}
