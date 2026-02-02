package com.day11BubbleSort;

import java.util.Arrays;

public class BubbleSortPractice06 {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = { 7, 2, 5, 1, -7, -3, 0, 10 };

		for (int i = 0; i < arr.length - 1; i++) {
			boolean flag = false;
			for (int j = 0; j < arr.length - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					flag = true;
				}
			}
			if (!flag) {
				break;
			}
		}

		System.out.println(Arrays.toString(arr));

	}
}
