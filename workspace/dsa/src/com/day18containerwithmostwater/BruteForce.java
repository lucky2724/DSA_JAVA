package com.day18containerwithmostwater;

public class BruteForce {
	public static void main(String[] args) {
		int[] arr = { 3, 8, 5, 4, 7 };

		int max = Integer.MIN_VALUE;

		for (int i = 0; i < arr.length-1; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				int area = (j - i) * Math.min(arr[j], arr[i]);
				max = Math.max(max, area);
			}
		}
		System.out.println("Container with most water : " + max);
	}

}
