package com.day11BubbleSort;

import java.util.Arrays;

public class BubbleSort {
	public static void main(String[] args) {
		System.out.println("main mmethod started..");

		int arr[] = { 9, 3, 7, 1, 6, 2 };

		for (int i = 0; i < arr.length - 1; i++) {
			boolean flag = true;
			for (int j = 0; j < arr.length - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					flag = false;
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
			if (flag == true) {
				break;
			}
		}

		System.out.println(Arrays.toString(arr));
	}
}
