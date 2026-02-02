package com.day22threeSumclosest;

public class LC16threeSumClosest {
	public static void main(String[] args) {

		int[] arr = { -1, 2, 1, -4 };
		int target = 1;

		int mingap = Integer.MAX_VALUE;
		int closestSum = 0;

		for (int i = 0; i < arr.length - 2; i++) {
			for (int j = i + 1; j < arr.length - 1; j++) {
				for (int k = j + 1; k < arr.length; k++) {

					int sum = arr[i] + arr[j] + arr[k];
					int gap = Math.abs(sum - target);

					if (gap < mingap) {
						mingap = gap;
						closestSum = sum;
					}
				}
			}
		}

		System.out.println("Closest Sum = " + closestSum);
		System.out.println("Minimum Gap = " + mingap);
	}
}
