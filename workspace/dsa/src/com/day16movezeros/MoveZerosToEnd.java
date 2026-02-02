package com.day16movezeros;

import java.util.Arrays;

public class MoveZerosToEnd {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = {90, 0, 1, 0, 3, 0, -6, 12, 0,9 };

		int j = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
				j++;
			}
		}

		System.out.println(Arrays.toString(arr));
	}
}
