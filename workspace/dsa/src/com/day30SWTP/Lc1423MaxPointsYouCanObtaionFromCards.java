package com.day30SWTP;

public class Lc1423MaxPointsYouCanObtaionFromCards {
	public static void main(String[] args) {
		System.out.println("main method started");

		int[] arr = { 6, 2, 3, 4, 7, 2, 1, 7, 1 };

		int k = 4;

		int lSum = 0;
		int rSum = 0;

		int maxSum = 0;
		
		 if (k == arr.length) {
	            int sum = 0;
	            for (int x : arr) sum += x;
	            System.out.println(sum);
	            return;
	        }
		
		for (int i = 0; i < k; i++) {
			lSum += arr[i];
		}

		maxSum = lSum;

		int rI = arr.length - 1;

		for (int i = k - 1; i >= 0; i--) {
			lSum -= arr[i];
			rSum += arr[rI];
			rI--;
			maxSum = Math.max(maxSum, lSum + rSum);
		}
		System.out.println(maxSum);
	}
}
