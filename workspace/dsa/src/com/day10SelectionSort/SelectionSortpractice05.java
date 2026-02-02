package com.day10SelectionSort;

import java.util.Arrays;

public class SelectionSortpractice05 {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = { 3, 4, 1, -4, -8, 0, 2, 10 };

		for (int i = 0; i < arr.length - 1; i++) {
			int mini = i;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[j] < arr[mini]) {
					mini = j;
				}
			}
			int temp = arr[i];
			arr[i] = arr[mini];
			arr[mini] = temp;
		}

		System.out.println(Arrays.toString(arr));

	}
}
