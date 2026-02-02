package com.day18containerwithmostwater;

public class ContainerWithMostWater2 {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int[] arr = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };

		int max = 0;

		int l = 0;
		int r = arr.length - 1;

		while (l < r) {
			int area = (r - l) * Math.min(arr[r], arr[l]);

			max = Math.max(max, area);

			if (arr[l] > arr[r]) {
				r--;
			} else {
				l++;
			}
		}

		System.out.println(max);
	}
}
