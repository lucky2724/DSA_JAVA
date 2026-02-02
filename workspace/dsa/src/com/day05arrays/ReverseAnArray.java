package com.day05arrays;

import java.util.Arrays;

public class ReverseAnArray {
	static void reverseArray(int arr[]) {
		int l = 0;
		int r = arr.length - 1;

		while (l < r) {
			int temp = arr[l];
			arr[l] = arr[r];
			arr[r] = temp;

			l++;
			r--;
		}
		System.out.println(Arrays.toString(arr));
	}

	public static void main(String[] args) {
		System.out.println("main method started !!");

		int arr[] = { 10, 20, 30, 40, 50 };

		reverseArray(arr);
	}
}
