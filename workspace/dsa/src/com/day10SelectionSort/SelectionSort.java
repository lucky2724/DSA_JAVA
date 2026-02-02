package com.day10SelectionSort;

import java.util.Arrays;

public class SelectionSort {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = { 7, 3, 9, 1, 6, 2 };

		for (int i = 0; i < arr.length - 1; i++) {
			int min = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[min]) {
					min = j;
				}
			}

			int temp = arr[i];
			arr[i] = arr[min];
			arr[min] = temp;
		}

		System.out.println(Arrays.toString(arr));
	}
}
