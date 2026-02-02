package com.day05arrays;

public class TraverseAnArray {
	public static void main(String[] args) {
		System.out.println("main method started");

		int[] arr = { 10, 20, 30, 40, 50 };

		for (int i = 0; i <= arr.length - 1; i++) {
			System.out.print(arr[i] + " ");
		}
	}
}
