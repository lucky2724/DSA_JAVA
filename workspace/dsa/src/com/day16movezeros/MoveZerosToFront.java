package com.day16movezeros;

import java.util.Arrays;

public class MoveZerosToFront {
	public static void main(String[] args) {

		System.out.println("main method started..");

		int arr[] = { 9, 5, 0, 1, 0, 4, 2, 0 };

		int j = 0;

		for (int i = 1; i < arr.length; i++) {
			if (arr[i] == 0) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j++;
			}
		}

		System.out.println(Arrays.toString(arr));
	}
}
