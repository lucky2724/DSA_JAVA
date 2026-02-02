package com.day18containerwithmostwater;

public class LC_11ContainerWithMostWater {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = { 3, 8, 5, 4, 7 };

		int l = 0;
		int r = arr.length - 1;

		int max = 0;

		while (l < r) {
			int area = (r - l) * Math.min(arr[l], arr[r]);
			max = Math.max(max, area);

			if (arr[l] <= arr[r]) {
				l++;
			} else {
				r--;
			}
		}
		System.out.println("Container with Most Water : " + max);
	}
}
