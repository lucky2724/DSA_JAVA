package com.day11BubbleSort;

import java.util.Arrays;

public class BubbleSortPractice04 {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = { 88, 56, 37, 32, 33, 90, 18, 54 };

		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = 0; j < arr.length - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		
		System.out.println(Arrays.toString(arr));
	}
}
