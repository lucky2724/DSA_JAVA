package com.day10SelectionSort;

import java.util.Arrays;

public class SelectionSortPractice04 {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = { 2, 5, 8, 3, 1, 7 };

		for (int i = 0; i < arr.length - 1; i++) {
			int min = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[min]) {
					min = j;
				}
			}

			int temp = arr[min];
			arr[min] = arr[i];
			arr[i] = temp;
		}
		
		System.out.println(Arrays.toString(arr));
	}
}
