package com.day11BubbleSort;

import java.util.Arrays;

public class BubbleSortPractice05 {
	public static void main(String[] args) {
		System.out.println("main method started..");

		int arr[] = { 2, 3, 4, 2, 1, 3, 4, 5, 0,-7,-1,3, 1 };

		for (int i = 0; i < arr.length - 1; i++) {
			for (int j = 0; j < arr.length-i-1; j++) {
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
