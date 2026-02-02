package com.day11BubbleSort;

import java.util.Arrays;

public class BubbleSortPractice03 {
	public static void main(String[] args) {
		System.out.println("mainn method started..");

		int arr[] = { 9, 4, 2,0, 6, 8, 1,7 };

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
